
package com.app.ExcelToDB.details.services;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.app.ExcelToDB.details.models.PaymentMode;
import com.app.ExcelToDB.details.models.PaymentMode402;
import com.app.ExcelToDB.details.models.PlanAdditionalInfo;
import com.app.ExcelToDB.details.models.PlanResponseAmountOption;
import com.app.ExcelToDB.details.models.PlanResponseParam;
import com.app.ExcelToDB.details.models.ResponseAmountOption;
import com.app.ExcelToDB.details.models.BlrAdditionalInfo;
import com.app.ExcelToDB.details.models.BlrAdditionalInfoPayment;
import com.app.ExcelToDB.details.models.BlrCustomerParam;
import com.app.ExcelToDB.details.models.BlrPaymentChannel;
import com.app.ExcelToDB.details.models.BlrPaymentChannel402;
import com.app.ExcelToDB.details.models.BlrResponseParam;
import com.app.ExcelToDB.details.models.CustParamGroup;
import com.app.ExcelToDB.details.models.Sheet1DB;
import com.app.ExcelToDB.details.models.UpmsBillerParam;
import com.app.ExcelToDB.details.repositories.Sheet1Repository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.transaction.Transactional;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class Sheet1Service {

    private final Sheet1Repository sheet1Repository;
    private final ObjectMapper mapper = new ObjectMapper(); 

    public Sheet1Service(Sheet1Repository sheet1Repository) {
        this.sheet1Repository = sheet1Repository;
    }

    @Transactional
    public List<Sheet1DB> save(MultipartFile file) throws Exception {
        List<Sheet1DB> sheet1dbs = parseExcel(file);
        return sheet1Repository.saveAll(sheet1dbs);
    }

    public List<Sheet1DB> parseExcel(MultipartFile file) throws Exception {
        List<Sheet1DB> list = new ArrayList<>();
        try (InputStream is = file.getInputStream();
        		  
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);
                     
            Iterator<Row> rows = sheet.iterator();

            if (rows.hasNext()) rows.next(); // skip header row

            while (rows.hasNext()) {
                Row currentRow = rows.next();

               //  Read all cells (agar koi null ho toh safe string return hoga)
                String blr_id = getCellValueAsString(currentRow.getCell(0));
                String blr_name = getCellValueAsString(currentRow.getCell(1));
                String blr_alias_name = getCellValueAsString(currentRow.getCell(2));
                String blr_category_name = getCellValueAsString(currentRow.getCell(3));
                String biller_SubCategory = getCellValueAsString(currentRow.getCell(4));
                String blr_mode = getCellValueAsString(currentRow.getCell(5));
                String blr_accepts_adhoc = getCellValueAsString(currentRow.getCell(6));
                String blr_ownership = getCellValueAsString(currentRow.getCell(7));
                String blr_coverage = getCellValueAsString(currentRow.getCell(8));
                String blr_payment_modes = getCellValueAsString(currentRow.getCell(9));

                //List<PaymentMode>
                List<PaymentMode> paymentModes = new ArrayList<>();
                if (blr_payment_modes != null && !blr_payment_modes.isBlank()) {
                    try {
                        paymentModes = mapper.readValue(
                                blr_payment_modes,
                                new TypeReference<List<PaymentMode>>() {}
                        );
                    } catch (Exception e) {
                        System.out.println("⚠️ Failed to parse payment modes JSON: " + e.getMessage());
                    }
                }

                
                String blr_payment_channels = getCellValueAsString(currentRow.getCell(10));
                
                List<BlrPaymentChannel> blrpaymentChannels = new ArrayList<>();
                if (blr_payment_channels != null && !blr_payment_channels.isBlank()) {
                    try {
                        blrpaymentChannels = mapper.readValue(
                                blr_payment_channels,
                                new TypeReference<List<BlrPaymentChannel>>() {}
                        );
                    } catch (Exception e) {
                        System.out.println("Failed to parse blr_payment_channel JSON: " + e.getMessage());
                    }
                }
                
                String blr_effctv_from = getCellValueAsString(currentRow.getCell(11));
                String blr_effctv_to = getCellValueAsString(currentRow.getCell(12));
                String blr_customer_params = getCellValueAsString(currentRow.getCell(13));
                
                List<BlrCustomerParam> blrcustomerParams = new ArrayList<>();
                if (blr_customer_params != null && !blr_customer_params.isBlank()) {
                    try {
                        blrcustomerParams = mapper.readValue(
                                blr_customer_params,
                                new TypeReference<List<BlrCustomerParam>>() {}
                        );
                    } catch (Exception e) {
                        System.out.println("Failed to parse customer params JSON: " + e.getMessage());
                    }
                }

                
                String blr_response_params = getCellValueAsString(currentRow.getCell(14));
                
               
                String blr_additional_info = getCellValueAsString(currentRow.getCell(15));
                
                List<BlrAdditionalInfo> blrAdditionalInfos = new ArrayList<>();
                if (blr_additional_info != null && !blr_additional_info.isBlank()) {
                    try {
                        String trimmed = blr_additional_info.trim();
                        if (trimmed.startsWith("[")) {
                            blrAdditionalInfos = mapper.readValue(
                                    blr_additional_info,
                                    new com.fasterxml.jackson.core.type.TypeReference<List<BlrAdditionalInfo>>() {}
                            );
                        } else if (trimmed.startsWith("{")) {
                            BlrAdditionalInfo single = mapper.readValue(blr_additional_info, BlrAdditionalInfo.class);
                            blrAdditionalInfos.add(single);
                        } else {
                            BlrAdditionalInfo raw = new BlrAdditionalInfo();
                            raw.setParamName(null);
                            raw.setParamValue(blr_additional_info);
                            blrAdditionalInfos.add(raw);
                        }
                    } catch (Exception e) {
                        System.out.println("Failed to parse blr_additional_info JSON: " + e.getMessage());
                    }
                }
                
                String blr_additional_info_payment = getCellValueAsString(currentRow.getCell(16));
                
                List<BlrAdditionalInfoPayment> infoPayments = new ArrayList<>();
                if (blr_additional_info_payment != null && !blr_additional_info_payment.isBlank()) {
                    try {
                        infoPayments = mapper.readValue(
                                blr_additional_info_payment,
                                new TypeReference<List<BlrAdditionalInfoPayment>>() {}
                        );
                    } catch (Exception e) {
                        System.out.println("Failed to parse blr_additional_info_payment JSON: " + e.getMessage());
                    }
                }

                
                String entity_status = getCellValueAsString(currentRow.getCell(17));
                String blr_pmt_amt_exactness = getCellValueAsString(currentRow.getCell(18));
                String fetch_requirement = getCellValueAsString(currentRow.getCell(19));
                String support_validation_api = getCellValueAsString(currentRow.getCell(20));
                String blr_description = getCellValueAsString(currentRow.getCell(21));
                String enable_reversal_elimination = getCellValueAsString(currentRow.getCell(22));
                String support_402_api_flag = getCellValueAsString(currentRow.getCell(23));
                String blr_timeout = getCellValueAsString(currentRow.getCell(24));
                String blr_payment_modes_402 = getCellValueAsString(currentRow.getCell(25));
                String blr_payment_channels_402 = getCellValueAsString(currentRow.getCell(26));
                String blr_cust_param_group = getCellValueAsString(currentRow.getCell(27));
                String plan_mdm_requirement = getCellValueAsString(currentRow.getCell(28));
                String blr_plan_additional_info = getCellValueAsString(currentRow.getCell(29));
                String blr_plan_response_params = getCellValueAsString(currentRow.getCell(30));
                String blr_Response_Type = getCellValueAsString(currentRow.getCell(31));
                String Upms_Enabled = getCellValueAsString(currentRow.getCell(32));
                String Upms_BillerParams = getCellValueAsString(currentRow.getCell(33));
                String Clickpay_Enabled = getCellValueAsString(currentRow.getCell(34));
                String Clickpay_value = getCellValueAsString(currentRow.getCell(35));
                
                Sheet1DB s1 = new Sheet1DB(
                        null,
                        blr_id,
                        blr_name,
                        blr_alias_name,
                        blr_category_name,
                        biller_SubCategory,
                        blr_mode,
                        blr_accepts_adhoc,
                        blr_ownership,
                        blr_coverage,
                        blr_effctv_from,
                        blr_effctv_to,
                        entity_status,
                        blr_pmt_amt_exactness,
                        fetch_requirement,
                        support_validation_api,
                        blr_description,
                        enable_reversal_elimination,
                        support_402_api_flag,
                        blr_timeout,
                        plan_mdm_requirement,
                        blr_Response_Type,
                        Upms_Enabled,
                       
                        Clickpay_Enabled,
                        Clickpay_value,
                        new ArrayList<>(), //  start empty list
                        new ArrayList<>(),
                        new ArrayList<>(),
                        new ArrayList<>(),
                        new ArrayList<>(),
                        new ArrayList<>(),
                        new ArrayList<>(),
                        new ArrayList<>(),
                        new ArrayList<>(),
                        new ArrayList<>(),
                        new ArrayList<>(),
                        new ArrayList<>(),
                        new ArrayList<>(),
                        new ArrayList<>()
                );
                List<BlrResponseParam> responseParams = new ArrayList<>();
                List<ResponseAmountOption> responseAmountOptions = new ArrayList<>();

                if (blr_response_params != null && !blr_response_params.isBlank()) {
                    try {
                        JsonNode root = mapper.readTree(blr_response_params);

                        // Parse params
                        if (root.has("params")) {
                            for (JsonNode node : root.get("params")) {
                                BlrResponseParam param = new BlrResponseParam();
                                param.setParamName(node.path("paramName").asText(null));
                                param.setDataType(node.path("dataType").asText(null));
                                param.setOptional(node.path("optional").asBoolean(false));
                                param.setMinLength(node.path("minLength").isNull() ? null : node.path("minLength").asInt());
                                param.setMaxLength(node.path("maxLength").isNull() ? null : node.path("maxLength").asInt());
                                param.setMinValue(node.path("minValue").isNull() ? null : node.path("minValue").asDouble());
                                param.setMaxValue(node.path("maxValue").isNull() ? null : node.path("maxValue").asDouble());
                                param.setVisibility(node.path("visibility").asBoolean(false));
                                param.setUniqueParam(node.path("unique").asBoolean(false));
                                param.setRegex(node.path("regex").asText(null));
                                param.setValuesText(node.path("values").toString());

                                param.setSheet1(s1);
                                responseParams.add(param);
                            }
                        }

                        // amountOptions[].amountBreakupSet[]
                        if (root.has("amountOptions")) {
                            for (JsonNode optionNode : root.get("amountOptions")) {
                                JsonNode arr = optionNode.get("amountBreakupSet");
                                if (arr != null && arr.isArray()) {
                                    List<String> breakupValues = new ArrayList<>();
                                    for (JsonNode val : arr) {
                                        breakupValues.add(val.asText().trim());
                                    }

                                    ResponseAmountOption option = new ResponseAmountOption();
                                    option.setAmountBreakupSet(breakupValues);
                                    option.setSheet1(s1);
                                    responseAmountOptions.add(option);
                                }
                            }
                        }
                    } catch (Exception e) {
                        System.out.println("Failed to parse blr_response_params JSON: " + e.getMessage());
                    }
                }
                
                // blr_payment_modes_402
                List<PaymentMode402> paymentModes402 = new ArrayList<>();
                if (blr_payment_modes_402 != null &&
                    blr_payment_modes_402.isBlank() && !blr_payment_modes_402.equals("[]")) {
                    try {
                        List<String> modes = mapper.readValue(
                            blr_payment_modes_402,
                            new TypeReference<List<String>>() {}
                        );
                        for (String m : modes) {
                            PaymentMode402 pm = new PaymentMode402();
                            pm.setMode(m);
                            pm.setSheet1(s1);   
                            paymentModes402.add(pm);
                        }
                        s1.setPaymentModes402(paymentModes402);
                       
                    } catch (Exception e) {
                        System.out.println("PaymentModes402 parse error: " + e.getMessage());
                    }
                }
                
                List<BlrPaymentChannel402> channel402List = new ArrayList<>();

                if (blr_payment_channels_402 != null && !blr_payment_channels_402.isBlank() && !blr_payment_channels_402.equals("[]")) {
                    try {
                        List<String> channels = mapper.readValue(
                            blr_payment_channels_402,
                            new TypeReference<List<String>>() {}
                        );
                        for (String ch : channels) {
                            BlrPaymentChannel402 c = new BlrPaymentChannel402();
                            c.setChannel(ch);
                            c.setSheet1(s1); 
                            channel402List.add(c);
                        }
                        s1.setBlrPaymentChannels402(channel402List);

                    } catch (Exception e) {
                        System.out.println("Failed to parse blr_payment_channels_402 JSON: " + e.getMessage());
                    }
                }
                
                // blr_cust_param_group
                List<CustParamGroup> custParamGroups = new ArrayList<>();
                if (blr_cust_param_group != null && !blr_cust_param_group.isBlank() && !blr_cust_param_group.equals("{}")) {
                    try {
                        JsonNode rootNode = mapper.readTree(blr_cust_param_group);

                        JsonNode groupsNode = rootNode.get("groups");
                        if (groupsNode != null && groupsNode.isArray()) {
                            for (JsonNode g : groupsNode) {
                                CustParamGroup cpg = new CustParamGroup();
                                cpg.setGroups(g.asText());  
                                cpg.setSheet1(s1);           
                                custParamGroups.add(cpg);
                            }
                        }

                    } catch (Exception e) {
                        System.out.println("Failed to parse cust_param_group JSON: " + e.getMessage());
                    }
                }
                
                
                List<PlanAdditionalInfo> planAdditionalInfos = new ArrayList<>();
                if ( blr_plan_additional_info != null && ! blr_plan_additional_info.isBlank()) {
                    try {
                    	planAdditionalInfos = mapper.readValue(
                    			blr_plan_additional_info,
                                new TypeReference<List<PlanAdditionalInfo>>() {}
                        );
                    } catch (Exception e) {
                        System.out.println("Failed to parse blr_additional_info_payment JSON: " + e.getMessage());
                    }
                }
                
                
                
             // Parse blr_plan_response_params column
                List<PlanResponseParam> planParams = new ArrayList<>();
                List<PlanResponseAmountOption> amountOptions = new ArrayList<>();
                
                if (blr_plan_response_params != null && !blr_plan_response_params.isBlank()) {
                    try {
                        JsonNode root = mapper.readTree(blr_plan_response_params);

                        // Params
                        JsonNode paramsNode = root.get("params");
                        if (paramsNode != null && paramsNode.isArray()) {
                            for (JsonNode p : paramsNode) {
                                PlanResponseParam prp = new PlanResponseParam();
                                prp.setParamName(p.get("paramName").asText());
                                prp.setDataType(p.get("dataType").asText());
                                prp.setSheet1(s1);   
                                planParams.add(prp);
                            }
                        }

                        // Amount Options
                        JsonNode amountNode = root.get("amountOptions");
                        if (amountNode != null && amountNode.isArray()) {
                            for (JsonNode ao : amountNode) {
                                JsonNode breakupSet = ao.get("amountBreakupSet");
                                if (breakupSet != null && breakupSet.isArray()) {
                                    for (JsonNode b : breakupSet) {
                                        PlanResponseAmountOption opt = new PlanResponseAmountOption();
                                        opt.setAmountBreakupSet(b.asText());
                                        opt.setSheet1(s1);   
                                        amountOptions.add(opt);
                                    }
                                }
                            }
                        }

                    } catch (Exception e) {
                        System.out.println("Failed to parse blr_plan_response_params JSON: " + e.getMessage());
                    }
                }
                
                List<UpmsBillerParam> upmsBillerParams = new ArrayList<>();
                if ( Upms_BillerParams != null && ! Upms_BillerParams.isBlank()) {
                    try {
                    	upmsBillerParams = mapper.readValue(
                    			Upms_BillerParams,
                                new TypeReference<List<UpmsBillerParam>>() {}
                        );
                    } catch (Exception e) {
                        System.out.println("⚠️ Failed to parse Upms_BillerParams JSON: " + e.getMessage());
                    }
                }

                //  link children to parent
                for (PaymentMode mode : paymentModes) {
                    mode.setSheet1(s1);
                }
                s1.setPaymentModes(paymentModes);
                
                for (BlrPaymentChannel channel : blrpaymentChannels) {
                    channel.setSheet1(s1);
                }
                s1.setBlrpaymentChannels(blrpaymentChannels);
                
                for (BlrCustomerParam param : blrcustomerParams) {
                    param.setSheet1(s1);
                }
                s1.setBlrcustomerParams(blrcustomerParams);
                
                s1.setResponseParams(responseParams);
                s1.setResponseAmountOptions(responseAmountOptions);

                for (BlrAdditionalInfo ai : blrAdditionalInfos)  ai.setSheet1(s1);   
                s1.setBlrAdditionalInfos(blrAdditionalInfos);
                
                for (BlrAdditionalInfoPayment ip : infoPayments) {
                    ip.setSheet1(s1);
                }
                s1.setBlrAdditionalInfoPayments(infoPayments);
                
                for (PaymentMode402 ch : paymentModes402) {
                    ch.setSheet1(s1);
                }
                s1.setPaymentModes402(paymentModes402);  // shi karna hai
                
                for (BlrPaymentChannel402 ch : channel402List) {
                    ch.setSheet1(s1);
                }
                s1.setBlrPaymentChannels402(channel402List);
                
                for (CustParamGroup cg : custParamGroups) {
                    cg.setSheet1(s1);
                }
                s1.setCustParamGroups(custParamGroups);
                
                for (PlanAdditionalInfo ip : planAdditionalInfos) {
                    ip.setSheet1(s1);
                }
                s1.setPlanAdditionalInfos(planAdditionalInfos);

                s1.setPlanResponseParams(planParams);
                s1.setPlanResponseAmountOptions(amountOptions);
                
                for (UpmsBillerParam ub : upmsBillerParams) {
                    ub.setSheet1(s1);
                }
                s1.setUpmsBillerParams(upmsBillerParams);
                

                list.add(s1);
            }
        } catch (Exception e) {
            throw new Exception("Failed to parse Excel file: " + e.getMessage(), e);
        }
        return list;
    }

    private String getCellValueAsString(Cell cell) {
        if (cell == null) return "";
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue();
            case NUMERIC -> {
                if (DateUtil.isCellDateFormatted(cell)) {
                    yield String.valueOf(cell.getDateCellValue());
                } else {
                    double d = cell.getNumericCellValue();
                    yield (d == Math.floor(d)) ? String.valueOf((long) d) : String.valueOf(d);
                }
            }
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            case FORMULA -> { 
                try {
                    yield cell.getStringCellValue();
                } catch (IllegalStateException e) {
                    yield String.valueOf(cell.getNumericCellValue());
                }
            }
            default -> "";
        };
    }

    public List<Sheet1DB> findAll() {
        return sheet1Repository.findAll();
    }
}
