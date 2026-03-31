Feature: Product work feature

Background:
  Given user Launch "Firefox"
  When User Launch Url
  Then enters "agent@gmail.com" and "Agent@123" in the Agent signin page
  And user click on signin button to login and validate

@Login
Scenario Outline: To test the functionality of the Agent Login page
  When User Launch Url
  Then enters "<AgentUser>" and "<AgentPass>" in the Agent signin page
  And user click on signin button to login and validate
  Then Assert the Login page 

Examples:
  | AgentUser       | AgentPass  |
  | agent@gmail.com | Agent@123  |

@Assigning_the_product
Scenario: Select job and assign product
  When click on not yet started
  And User Enter "<UserID>"
  And Click on product
  And Click on Assign me
  Then Assert the assinging page 
@In_Progress
Scenario Outline: Enter job and update product details
  When Click InProgress
  And User Enter "<UserID>"
  And Double click on product
  And Click on Edit
  And Click Zoom
  And Enter Short French Description "<FrenchDescription>"
  And Enter Short English Description "<EnglishDescription>"
  And Enter pack "<Size>"
  And Enter Variant French "<VariantFrench>"
  And Enter Variant English "<VariantEnglish>"
  And Enter product French Name "<FrenchName>"
  And Enter product English Name "<EnglishName>"
  And Net content English 
  And Net content French
  And Sub brand name english
  And Sub brand name French
  And Enter Functional name English "<FunctionalEnglish>"
  And Enter Functional name French "<FunctionalFrench>"
  And Choose Global Product GPC
  And Choose IV
  And Select Country
  And Enter Brand English "<BrandEnglish>"
  And Enter Brand French "<BrandFrench>"
  And click nutritions and ingredints
  And Save and Mark complete
  Then Assert the in progress page
  

Examples:
  | UserID | FrenchDescription | EnglishDescription | Size | VariantFrench | VariantEnglish | FrenchName | EnglishName | FunctionalEnglish | FunctionalFrench | BrandEnglish | BrandFrench |
  | 1311   | Desc FR          | Desc EN           | 500g | Var FR        | Var EN        | Nom FR     | Name EN     | Func EN           | Func FR          | Brand EN     | Brand FR    |

@InCapture
Scenario: Agent logout and QA login
  When User Launch Url
  And user enters "contentcaptureqa@gmail.com" and "Agent@123"
  When User Click on Ready for QA
  And User Assign Ready for QA
  Then Assert the Capture_content
  
  Examples:
  | contentcaptureqa user      | AgentPass  |
  | contentcaptureqa@gmail.com | Agent@123  |

@InCapture_progress
Scenario Outline: Enter job and update2 product details
  When User Launch Url
  And user enters "contentcaptureqa@gmail.com" and "Agent@123" 
  And User click QA in progress
  And QA_in_Enter_product_id "<ProductID>"
  And Click on Add error
  When Reject it
  Then Assert the Rejection page

Examples:
  | ProductID |
  | 12345     |


@InAgent_Resolve_the_issues
Scenario Outline: Enter job and resolve product issues
  When User Launch Url
  Then enters "agent@gmail.com" and "Agent@123" in the Agent signin page
  And user click on signin button to login and validate
  And Click on Reject section
  And User Enter "<UserID>"
  And Double click on product
  And Reasolve the issues and mark complete
  Then Assert the Issue resolved
  
@InCapture_Ready_for_QA
Scenario Outline: After resolving issue Ready for QA
 When User Launch Url
  And user enters "contentcaptureqa@gmail.com" and "Agent@123"
  When User Click on Ready for QA
  And User Assign Ready for QA
  Then Assert the Capture_content
 
 
@InCapture_progress_Ready_for_QA
Scenario Outline: Enter job and update2 product details
  When User Launch Url
  And user enters "contentcaptureqa@gmail.com" and "Agent@123" 
  And User click QA in progress
  And QA_in_Enter_product_id "<ProductID>"
  And mark complete Ready for ready QC
  Then Assert the page InCapture_progress_Ready_for_QC
  
@In_QC_Process
Scenario: QC Assinging the product
  When User Launch Url
  And user enters QC Login "gs1seniorqc@gmail.com" and "Agent@123"
  When User Click on Ready for QC
  And QC_in_Enter_product_id "<ProductID>"
  When User Click on Ready for QC
  And User Assign Ready for QC
  And Assert the QC Process
  
   Examples:
  | gs1seniorqc user       | AgentPass  |
  | gs1seniorqc@gmail.com  | Agent@123  |
  
@In_QC_Completing_Progress
Scenario: QC Completing the product  

 When User Launch Url
 And user enters QC Login "gs1seniorqc@gmail.com" and "Agent@123"
 When Click QC Progress
 And QC_in_Enter_product_id "<ProductID>"
 And Click on QC  Add error
 And Mark Complete
 Then assert the QC Complete
 


 

 
 
  

  
  