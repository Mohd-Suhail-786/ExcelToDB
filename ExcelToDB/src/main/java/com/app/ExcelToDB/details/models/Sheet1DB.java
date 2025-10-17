package com.app.ExcelToDB.details.models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "sheet1")
public class Sheet1DB {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String blr_id;
    private String blr_name;
    private String blr_alias_name;
    private String blr_category_name;
    private String biller_SubCategory;
    private String blr_mode;
    private String blr_accepts_adhoc;   
    private String blr_ownership;
    private String blr_coverage;

//    @Lob
//    @Column(columnDefinition = "LONGTEXT")
//    private String blr_payment_modes;
    


//    @Lob
//    @Column(columnDefinition = "LONGTEXT")
//    private String blr_payment_channels;

    private String blr_effctv_from;
    private String blr_effctv_to;

//    @Lob
//    @Column(columnDefinition = "LONGTEXT")
//    private String blr_customer_params;

//    @Lob
//    @Column(columnDefinition = "LONGTEXT")
//    private String blr_response_params;

//    @Lob
//    @Column(columnDefinition = "LONGTEXT")
//    private String blr_additional_info;

//    @Lob
//    @Column(columnDefinition = "LONGTEXT")
//    private String blr_additional_info_payment;

    private String entity_status;
    private String blr_pmt_amt_exactness;
    private String fetch_requirement;
    private String support_validation_api;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String blr_description;

    private String enable_reversal_elimination;   // boolean
    private String support_402_api_flag;          // boolean 
    private String blr_timeout;

//    @Lob
//    @Column(columnDefinition = "LONGTEXT")
//    private String blr_payment_modes_402;

//    @Lob
//    @Column(columnDefinition = "LONGTEXT")
//    private String blr_payment_channels_402;

 //   private String blr_cust_param_group;
    private String plan_mdm_requirement;

//    @Lob
//    @Column(columnDefinition = "LONGTEXT")
//    private String blr_plan_additional_info;

//    @Lob
//    @Column(columnDefinition = "LONGTEXT")
//    private String blr_plan_response_params;

    private String blr_Response_Type;
    private String Upms_Enabled;     // boolean
//  private String Upms_BillerParams;
    private String Clickpay_Enabled; // boolean
    private String Clickpay_value;
    
    @OneToMany(mappedBy = "sheet1", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<PaymentMode> paymentModes = new ArrayList<>();
    
    @OneToMany(mappedBy = "sheet1", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<BlrPaymentChannel> blrpaymentChannels = new ArrayList<>();
    
    @OneToMany(mappedBy = "sheet1", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<BlrCustomerParam> blrcustomerParams = new ArrayList<>();
    
    @OneToMany(mappedBy = "sheet1", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BlrResponseParam> responseParams = new ArrayList<>();

    @OneToMany(mappedBy = "sheet1", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ResponseAmountOption> responseAmountOptions = new ArrayList<>();


    @OneToMany(mappedBy = "sheet1", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<BlrAdditionalInfo> blrAdditionalInfos = new ArrayList<>();
    
    @OneToMany(mappedBy = "sheet1", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<BlrAdditionalInfoPayment> blrAdditionalInfoPayments = new ArrayList<>();
    
    @OneToMany(mappedBy = "sheet1", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PaymentMode402> paymentModes402 = new ArrayList<>();

    @OneToMany(mappedBy = "sheet1", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BlrPaymentChannel402> blrPaymentChannels402 = new ArrayList<>();

    @OneToMany(mappedBy = "sheet1", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CustParamGroup> custParamGroups = new ArrayList<>();
    
    @OneToMany(mappedBy = "sheet1", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PlanAdditionalInfo> planAdditionalInfos = new ArrayList<>();

    @OneToMany(mappedBy = "sheet1", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PlanResponseParam> planResponseParams = new ArrayList<>();

    @OneToMany(mappedBy = "sheet1", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PlanResponseAmountOption> planResponseAmountOptions = new ArrayList<>();

    @OneToMany(mappedBy = "sheet1", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UpmsBillerParam> upmsBillerParams = new ArrayList<>();



}




//SET FOREIGN_KEY_CHECKS = 0;
//
//TRUNCATE TABLE payment_modes;
//TRUNCATE TABLE blr_response_params;
//TRUNCATE TABLE response_amount_options;
//TRUNCATE TABLE blr_additional_info;
//TRUNCATE TABLE sheet1;
//
//SET FOREIGN_KEY_CHECKS = 1;

