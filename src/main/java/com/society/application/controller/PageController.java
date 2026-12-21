package com.society.application.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.society.application.repository.FinancialConsultantRepo;
import com.society.application.repository.ManageBankRepo;
import com.society.application.model.ClientMaster;
import com.society.application.repository.ClientMasterRepo;

@Controller
public class PageController {
	@Autowired
	ClientMasterRepo clientMasterRepo;

	@Autowired
	ManageBankRepo manageBankRepo;

	@Autowired
	FinancialConsultantRepo addFinancialRepo;

	@GetMapping("/")
	public String login(Model model) {
		model.addAttribute("msg", "");
		return "index";
	}

	@GetMapping("/logout")
	public String logout() {
		return "index";
	}

	@GetMapping("/getHomePage")
	public String getHomePage() {
		return "dashboard/home";
	}

//	--------Dashboard--------

	@GetMapping("/dashboard")
	public String addMember() {
		return "dashboard/home";
	}

//	----------------Costmization-----------------------------

	@GetMapping("/CompanyDetails")
	public String getAllLoanId(Model model) {
		return "configuration/CompanyDetails";
	}

	@GetMapping("/FYMater")
	public String FYMater(Model model) {
		return "configuration/AddFinancialMaster";
	}

	@GetMapping("/AddBankAccount")
	public String AddBankAccount(Model model) {
		long maxId = manageBankRepo.getMaxId();
		String bankId = "BK" + "000" + (maxId + 1);
		model.addAttribute("bankId", bankId);
		return "configuration/AddBankAccount";
	}

	@GetMapping("/branchMaster")
	public String branch(Model model) {
		return "configuration/Branch";
	}

	@GetMapping("/addTaluka")
	public String talukaMaster(Model model) {
		return "configuration/AddTaluka";
	}

	// Relative Master
	@GetMapping("/relativeMaster")
	public String ShowRelativeMAsterPage() {
		return "configuration/RelativeMaster";
	}

	@GetMapping("/categoryMaster")
	public String CategoryMasterPage(Model model) {
		return "configuration/CategoryMaster";
	}

	@GetMapping("/CodeSetting")
	public String CodeSetting(Model model) {
		return "configuration/CodeSetting";
	}

	@GetMapping("/DirectorDetail")
	public String DirectorDetail(Model model) {
		return "configuration/DirectorDetail";
	}

	@GetMapping("/UserCreate")
	public String UserCreate(Model model) {
		return "configuration/UserCreate";
	}

	@GetMapping("/UserMenuAccess")
	public String UserMenuAccess(Model model) {
		return "configuration/UserMenuAccess";
	}

//	---------------CUSTOMER MODULE ----------------

	@GetMapping("/newCustomer")
	public String getNewCustomer(Model model) {

	    long maxId = clientMasterRepo.getMaxId();
	    long nextId = maxId + 1;

	    String customerId = "M" + String.format("%05d", nextId);
	    String customerNo = "C" + String.format("%05d", nextId);

	    model.addAttribute("customerId", customerId);
	    model.addAttribute("customerNo", customerNo);

	    return "customerModule/newCustomer";
	}	

	@GetMapping("/customerKyc")
	public String addMemberKyc(Model model) {
		return "customerModule/customerKyc";
	}

	@GetMapping("/viewSummary")
	public String memberAllDetails(Model model) {
		return "customerModule/viewSummary";
	}

	@GetMapping("/printReport")
	public String getmemberDetailRptt() {
		return "customerModule/printReport";
	}

	@GetMapping("/print/{id}")
	public String printCustomer(@org.springframework.web.bind.annotation.PathVariable("id") Long id,
	                            Model model) {

	    ClientMaster customer = clientMasterRepo.findById(id).orElse(null);

	    if (customer == null) {
	        return "redirect:/printReport";
	    }

	    model.addAttribute("customer", customer);

	    return "customerModule/customerPrint";
	}
	
	@GetMapping("/findCustomer")
	public String searchMember(Model model) {
		return "customerModule/findCustomer";
	}
	
	

//	--------------Manage Share -------------

	@GetMapping("/transferShare")
	public String shareIssue(Model model) {
		return "manageShare/transferShare";
	}

	@GetMapping("/unallotedShareReport")
	public String unallotedShareReport(Model model) {
		return "manageShare/unallotedShareReport";
	}

	@GetMapping("/shareCertificate")
	public String shareCertificate(Model model) {
		return "manageShare/shareCertificate";
	}

	@GetMapping("/generateDNO")
	public String DNOGenerate() {
		return "manageShare/generateDNO";
	}

//	 -------------Financial Consultant-----------------
	@GetMapping("/addNewConsultant")
	public String addAdvisor(Model model) {
		long maxId = addFinancialRepo.getMaxId();
		String financialCode = "FC" + "0000" + (maxId + 1);
		model.addAttribute("financialCode", financialCode);
		return "financialConsultant/addNewConsultant";
	}

	@GetMapping("/financialHierarchy")
	public String advisorTree() {
		return "financialConsultant/financialHierarchy";
	}

	@GetMapping("/advisorDownLine")
	public String advisorDownLine() {
		return "financialConsultant/advisorDownLine";
	}

	@GetMapping("/promotionManagement")
	public String collectorPromotion() {
		return "financialConsultant/promotionManagement";
	}

	@GetMapping("/idCardPrinting")
	public String idCardPrinting() {
		return "financialConsultant/idCardPrinting";
	}

//	=---------------------MANAGE TEAM------------------

	@GetMapping("/DesignationMaster")
	public String DesignationMaster() {
		return "manageTeam/DesignationMaster";
	}

	@GetMapping("/DepartmentMaster")
	public String DepartmentMaster() {
		return "manageTeam/DepartmentMaster";
	}

	@GetMapping("/AddNewTeamMember")
	public String addEmployee() {
		return "manageTeam/AddNewTeamMember";
	}

	@GetMapping("/EmployeeIDCardPrinting")
	public String EmployeeIDCardPrinting() {
		return "manageTeam/EmployeeIDCardPrinting";
	}

	@GetMapping("/SearchTeamMember")
	public String SearchEmployee() {
		return "manageTeam/SearchTeamMember";
	}

	// ------------------Manage Accounting --------------

	// Cashier
	@GetMapping("/newLedger")
	public String cashier(Model model) {
		return "manageAccounts/newLedger";
	}

	// Payment
	@GetMapping("/outgoingPayment")
	public String payment(Model model) {
		return "manageAccounts/OutgoingPayment";
	}

	// Receipt
	@GetMapping("/incomingReceipt")
	public String receipt(Model model) {
		return "manageAccounts/IncomingReceipt";
	}

	// Transfer
	@GetMapping("/cashTransfer")
	public String transfer() {
		return "manageAccounts/cashTransfer";
	}

	// Denomination Exchange
	@GetMapping("/manualJournal")
	public String denominationExchange() {
		return "manageAccounts/ManualJournal";
	}

	// Contra
	@GetMapping("/chequeClearing")
	public String contra(Model model) {
		return "manageAccounts/chequeClearing";
	}

	// Transaction List
	@GetMapping("/transactionList")
	public String transactionList() {
		return "manageAccounts/TransactionList";
	}

	// Bank Statement
	@GetMapping("/transfer")
	public String bankStatement() {
		return "accountSection/BankStatement";
	}

	// Contra / Daily Transaction Book
	@GetMapping("/contra")
	public String contraEntryPage() {
		return "accountSection/ContraEntry";
	}

	// Ledger Summary Report
	@GetMapping("/denominationExchange")
	public String ledgerSummaryReport() {
		return "accountSection/LedgerReport";
	}

	// Account Ledger Master
	@GetMapping("/accountLegMaster")
	public String accountLegMaster() {
		return "accountSection/AccountLegMaster";
	}

	// Incentive Payment
	@GetMapping("/incentivePayment")
	public String incentivePayment() {
		return "manageAccounts/IncentivePayment";
	}

	// MIS Interest Payment
	@GetMapping("/misInterest")
	public String misInterestPayment() {
		return "manageAccounts/MisInterestPayment";
	}

	// Mandate Deposit To Bank
	@GetMapping("/mandateDeposit")
	public String mandateDepositToBank() {
		return "manageAccounts/MandateDeposit";
	}

	// Cash Book
	@GetMapping("/cashBook")
	public String cashBook() {
		return "accountSection/CashBook";
	}

	// Funds Transfer Register
	@GetMapping("/transferBook")
	public String transferBook() {
		return "accountSection/TransferBookPage";
	}

	// Daily Transaction Book (Daybook)
	@GetMapping("/dayBook")
	public String dayBook() {
		return "accountSection/DayBook";
	}

	// Journal Entry Report
	@GetMapping("/journalReport")
	public String journalReport() {
		return "accountSection/JournalReport";
	}

//	--------SAVING OPENING--------

	@GetMapping("/savingsPlanMaster")
	public String SavingsPlanMaster() {
		return "savingsOpening/SavingScheme";
	}

	@GetMapping("/addSaving")
	public String AddSaving(Model model) {
		return "savingsOpening/CreateAccount";
	}

	@GetMapping("/savingsTransactionEntry")
	public String SavingsTransactionEntry(Model model) {
		return "savingsOpening/SavingsAccountActivity";
	}

	@GetMapping("/sBInterestGenerate")
	public String SBInterestGenerate() {
		return "savingsOpening/SavingAccountInterest";
	}

	@GetMapping("/sBPassbookPrint")
	public String SBPassbookPrint(Model model) {
		return "savingsOpening/SBPassbookPrint";
	}

	@GetMapping("/savingsStatement")
	public String savingsStatement(Model model) {
		return "savingsOpening/SavingsStatement";
	}

	@GetMapping("/accountCloser")
	public String AccountCloser(Model model) {
		return "savingsOpening/AccountCloser";
	}

	@GetMapping("/searchSavingsAccount")
	public String SearchSavingsAccount() {
		return "savingsOpening/SearchSavingsAccount";
	}

	@GetMapping("/sMSChargesDeduction")
	public String SMSChargesDeduction() {
		return "savingsOpening/SMSChargesDeduction";
	}

//	---------------------MANAGE POLICY-------------

	@GetMapping("/planMaster")
	public String planMaster(Model model) {
		return "managePolicy/PlanMaster";
	}

	@GetMapping("/addInvestment")
	public String addInvestment() {
		return "managePolicy/AddInvestment";
	}

	@GetMapping("/rDRenewal")
	public String rDRenewal() {
		return "managePolicy/RDRenewal";
	}

	@GetMapping("/dailyRenewalPayment")
	public String dailyRenewalPayment() {
		return "managePolicy/DailyRenewalPayment";
	}

	@GetMapping("/flexirenewal9828")
	public String flexirenewal9828() {
		return "managePolicy/Flexirenewal9828";
	}

	@GetMapping("/renewalPassbook")
	public String renewalPassbook() {
		return "managePolicy/RenewalPassbook";
	}

	@GetMapping("/policyRenewalReceiptf0be")
	public String policyRenewalReceiptf0be() {
		return "managePolicy/PolicyRenewalReceiptf0be";
	}

	@GetMapping("/policyRenewalReceiptb376")
	public String PolicyRenewalReceiptb376() {
		return "managePolicy/PolicyRenewalReceiptb376";
	}

	@GetMapping("/certificateIssue")
	public String CertificateIssue() {
		return "managePolicy/CertificateIssue";
	}

	@GetMapping("/investmentSearch")
	public String InvestmentSearch() {
		return "managePolicy/InvestmentSearch";
	}

//	-----------------ADMINISTRATION-------------------

	@GetMapping("/LoanPlan")
	public String LoanPlan(Model model) {
		return "LoanAdministration/LoanPlan";
	}

	@GetMapping("/LoanCalculator")
	public String LoanCalculator() {
		return "LoanAdministration/LoanCalculator";
	}

	@GetMapping("/LoanApplication")
	public String LoanApplication(Model model) {
		return "LoanAdministration/LoanApplication";
	}

	@GetMapping("/loanApplication9c5a")
	public String loanApplication9c5a(Model model) {
		return "LoanAdministration/LoanApplication9c5a";
	}

	@GetMapping("/loanRepaymentf159")
	public String loanRepaymentf159(Model model) {
		return "LoanAdministration/LoanRepaymentf159";
	}

	@GetMapping("/irregularEMIPaymentEntryf159")
	public String irregularEMIPaymentEntryf159(Model model) {
		return "LoanAdministration/IrregularEMIPaymentEntryf159";
	}

	@GetMapping("/regularLoanStatementf159")
	public String regularLoanStatementf159(Model model) {
		return "LoanAdministration/RegularLoanStatementf159";
	}

	@GetMapping("/irregularLoanStatementf159")
	public String irregularLoanStatementf159(Model model) {
		return "LoanAdministration/IrregularLoanStatementf159";
	}

	@GetMapping("/regularLoanDocumentPrint")
	public String regularLoanDocumentPrint(Model model) {
		return "LoanAdministration/RegularLoanDocumentPrint";
	}

	@GetMapping("/closedLoanReportf159")
	public String closedLoanReportf159(Model model) {
		return "LoanAdministration/ClosedLoanReportf159";
	}

	@GetMapping("/loanPreSettlementf159")
	public String loanPreSettlementf159(Model model) {
		return "LoanAdministration/LoanPreSettlementf159";
	}

	@GetMapping("/loanNocf159")
	public String loanNocf159(Model model) {
		return "LoanAdministration/LoanNocf159";
	}

	@GetMapping("/loanSearch")
	public String loanSearch(Model model) {
		return "LoanAdministration/LoanSearch";
	}

//	GOLD OPERATIONS-------------------

	@GetMapping("/goldLoanPlan")
	public String goldLoanPlan() {
		return "GoldOperation/Gold_LoanPlan";
	}

	@GetMapping("/LoanPlan9d5e")
	public String AllLoanId(Model model) {
		return "GoldOperation/LoanPlan9d5e";
	}

	// GoldLoanApplication7475
	@GetMapping("/goldLoanApplication7475")
	public String goldLoanApplication7475(Model model) {
		return "GoldOperation/GoldLoanApplication7475";
	}

	// GoldLoanApplication9c5a
	@GetMapping("/goldLoanApplication9c5a")
	public String goldLoanApplication9c5a(Model model) {
		return "GoldOperation/GoldLoanApplication9c5a";
	}

	@GetMapping("/goldLoanApplicationf780")
	public String goldLoanApplicationf780(Model model) {
		return "GoldOperation/GoldLoanApplicationf780";
	}

	@GetMapping("/loanRepayment9d5e")
	public String loanRepayment9d5e(Model model) {
		return "GoldOperation/LoanRepayment9d5e";
	}

	// GoldLoanDocumentPrint
	@GetMapping("/goldLoanDocumentPrint")
	public String goldLoanDocumentPrint(Model model) {
		return "GoldOperation/GoldLoanDocumentPrint";
	}

	// LoanPreSettlement9d5e.html
	@GetMapping("/loanPreSettlement9d5e")
	public String loanPreSettlement9d5e(Model model) {
		return "GoldOperation/LoanPreSettlement9d5e";
	}

	// ClosedLoanReport9d5e.html
	@GetMapping("/closedLoanReport9d5e")
	public String closedLoanReport9d5e(Model model) {
		return "GoldOperation/ClosedLoanReport9d5e";
	}

	// LoanNoc9d5e
	@GetMapping("/loanNoc9d5e")
	public String loanNoc9d5e(Model model) {
		return "GoldOperation/LoanNoc9d5e";
	}

	// GoldLoanSearch.jsp
	@GetMapping("/goldLoanSearch")
	public String goldLoanSearch(Model model) {
		return "GoldOperation/GoldLoanSearch";
	}

//---------------GROUP MANAGEMENT-----------------

	@GetMapping("/LoanPlan5c22")
	public String LoanPlan5c22(Model model) {
		return "GroupManage/LoanPlan5c22";
	}

	@GetMapping("/LoanGroupMaster")
	public String LoanGroupMaster(Model model) {
		return "GroupManage/LoanGroupMaster";
	}

	@GetMapping("/GroupLoanApplication")
	public String GroupLoanApplication(Model model) {
		return "GroupManage/GroupLoanApplication";
	}

	@GetMapping("/GroupLoanApproval9c5a")
	public String GroupLoanApproval9c5a(Model model) {
		return "GroupManage/GroupLoanApproval9c5a";
	}

	@GetMapping("/GroupLoanApprovalf780")
	public String GroupLoanApprovalf780(Model model) {
		return "GroupManage/GroupLoanApprovalf780";
	}

	@GetMapping("/LoanRepayment5c22")
	public String LoanRepayment5c22(Model model) {
		return "GroupManage/LoanRepayment5c22";
	}

	@GetMapping("/RegularLoanStatement5c22")
	public String RegularLoanStatement5c22(Model model) {
		return "GroupManage/RegularLoanStatement5c22";
	}

	@GetMapping("/ClosedLoanReportf159")
	public String ClosedLoanReportf159(Model model) {
		return "GroupManage/ClosedLoanReportf159";
	}

	@GetMapping("/LoanPreSettlement5c22")
	public String LoanPreSettlement5c22(Model model) {
		return "GroupManage/LoanPreSettlement5c22";
	}

	@GetMapping("/GroupLoanSearch")
	public String GroupLoanSearch(Model model) {
		return "GroupManage/GroupLoanSearch";
	}

//	-------------APPROVALS--------

	@GetMapping("/addMemberApproval")
	public String addMemberApproval(Model model) {
		return "approvalSection/AddMemberApproval";
	}

	@GetMapping("/shareIssueApproval")
	public String shareIssueApproval(Model model) {
		return "approvalSection/ShareIssueApproval";
	}

	@GetMapping("/advisorApproval")
	public String advisorApproval(Model model) {
		return "approvalSection/AdvisorApproval";
	}

	@GetMapping("/investmentApproval")
	public String investmentApproval(Model model) {
		return "approvalSection/InvestmentApproval";
	}

	@GetMapping("/Approvedd")
	public String Approvedd(Model model) {
		return "approvalSection/Approvedd";
	}

	@GetMapping("/recurringApproval")
	public String recurringApproval(Model model) {
		return "approvalSection/RecurringApproval";
	}

	@GetMapping("/Approvefd")
	public String Approvefd(Model model) {
		return "approvalSection/Approvefd";
	}

	@GetMapping("/SBTxnApproval")
	public String SBTxnApproval(Model model) {
		return "approvalSection/SBTxnApproval";
	}

	@GetMapping("/intraTransferApproval")
	public String intraTransferApproval(Model model) {
		return "approvalSection/IntraTransferApproval";
	}

	@GetMapping("/regularEMIApproval")
	public String regularEMIApproval(Model model) {
		return "approvalSection/RegularEMIApproval";
	}

	@GetMapping("/paymentEntryApproval")
	public String paymentEntryApproval(Model model) {
		return "approvalSection/PaymentEntryApproval";
	}

	@GetMapping("/maturityApplicationApproval")
	public String maturityApplicationApproval(Model model) {
		return "approvalSection/MaturityApplicationApproval";
	}

	@GetMapping("/CSPCashTransferApproval")
	public String CSPCashTransferApproval(Model model) {
		return "approvalSection/CSPCashTransferApproval";
	}

//	---------------Review & Fix -----------------

	@GetMapping("/getMemberRectification")
	public String getMemberRectification() {
		return "reviewAndFix/MemberRectification";
	}

	@GetMapping("/ShareRectification")
	public String getShareRectification() {
		return "reviewAndFix/ShareRectification";
	}

	@GetMapping("/advisorRectification")
	public String getAdvisorRectification() {
		return "reviewAndFix/AdvisorRectification";
	}

	@GetMapping("InvestmentRectification")
	public String showInvestmentRectificationPage() {
		return "reviewAndFix/InvestmentRectification";
	}

	@GetMapping("/renewalRectification")
	public String getrenewalRectification() {
		return "reviewAndFix/RenewalRectification";
	}

	@GetMapping("/DailyRenewalPaymentbbb6")
	public String DailyRenewalPaymentbbb6() {
		return "reviewAndFix/DailyRenewalPaymentbbb6";
	}

	@GetMapping("/FlexiRenewalbbb6")
	public String FlexiRenewalbbb6() {
		return "reviewAndFix/FlexiRenewalbbb6";
	}

	@GetMapping("/AddSavingbbb6")
	public String AddSavingbbb6() {
		return "reviewAndFix/AddSavingbbb6";
	}

	@GetMapping("/SavingTransactionDelete")
	public String getSavingTransactionDelete() {
		return "reviewAndFix/SavingTransactionDelete";
	}

	@GetMapping("/loanRectification")
	public String getloanRectification() {
		return "reviewAndFix/LoanApplication";
	}

	@GetMapping("/getGoldLoanRectification")
	public String getGoldLoanRectification() {
		return "reviewAndFix/GoldLoanRectification";
	}

	@GetMapping("GroupLoanRectification")
	public String showGroupLoanRectificationPage() {
		return "reviewAndFix/GroupLoanRectification";
	}

//	--------------------PAYOFF SECTION-------------------

	@GetMapping("/maturityMaster")
	public String getMaturityMaster() {
		return "payoffSection/MaturityMaster";
	}

	@GetMapping("/addMaturityApplication")
	public String addMaturityApplication(Model model) {
		return "payoffSection/MaturityApplication";
	}

	@GetMapping("/addMaturityPayment")
	public String addMaturityPayment(Model model) {
		return "payoffSection/MaturityPayment";
	}

	@GetMapping("/maturityPartPayment")
	public String maturityPartPayment() {
		return "payoffSection/MaturityPartPayment";
	}

	@GetMapping("/MatApplicationStatus")
	public String getMatApplicationStatus() {
		return "payoffSection/MatApplicationStatus";
	}

	@GetMapping("/matPaymentStatusPartly")
	public String matPaymentStatusPartly() {
		return "payoffSection/MatPaymentStatusPartly";
	}

	@GetMapping("/MaturityTrackingView")
	public String showMatpaymentststus(Model model) {
		return "payoffSection/MaturityTrackingPage";
	}

	@GetMapping("/approvedStatus")
	public String getApprovedStatus() {
		return "payoffSection/ApprovedStatus";
	}

//	---------------------BONUS MANAGEMENT-----------

	@GetMapping("/incentiveMaster")
	public String incentiveMaster(Model model) {
		return "bonusManage/IncentiveMaster";
	}

	@GetMapping("/incentiveGeneration")
	public String incentiveGeneration(Model model) {
		return "bonusManage/IncentiveGeneration";
	}

	@GetMapping("/incentiveDetailsPrint")
	public String incentiveDetailsPrint(Model model) {
		return "bonusManage/IncentiveDetailsPrint";
	}

	@GetMapping("/incentiveListPrint")
	public String incentiveListPrint(Model model) {
		return "bonusManage/IncentiveListPrint";
	}

//	---------------GENERATE REPORT------------

	@GetMapping("/InvestmentReport")
	public String getInvestmentReport() {
		return "generateReport/InvestmentReport";
	}

	@GetMapping("/addEmployeeCollection")
	public String addLedgerMaster(Model model) {
		return "generateReport/EmployeeCollection";
	}

	@GetMapping("/Chequeclearancestatus")
	public String getChequeClear() {
		return "generateReport/ChequeClear";
	}

	@GetMapping("/IncentivePaymentReport")
	public String getIncentivePaymentReport() {
		return "generateReport/IncentivePaymentReport";
	}

	@GetMapping("/RecurringDueReportView")
	public String ShowRecuringPage(Model model) {
		return "generateReport/RecurringDueReportPage";
	}

	@GetMapping("/approvedLoan")
	public String approvedLoan() {
		return "generateReport/ApprovedLoan";
	}

	@GetMapping("/LoanPaymentReport")
	public String getLoanPaymentReport() {
		return "generateReport/LoanPaymentReport";
	}

	@GetMapping("/DueEmiReport")
	public String getDueEmiReport() {
		return "generateReport/DueEmiReport";
	}

	@GetMapping("/EMIOverDueReportView")
	public String showPage(Model model) {
		return "generateReport/EmiOverDuePage";
	}

	@GetMapping("/regularEmiReport")
	public String regularEmiReport() {
		return "generateReport/RegularEmiReport";
	}

	@GetMapping("/LoanSheetPrint")
	public String getLoanSheetPrint() {
		return "generateReport/LoanSheetPrint";
	}

	@GetMapping("/policystatement")
	public String policystatement() {
		return "generateReport/PolicyStatement";
	}

	@GetMapping("/addProjectionReport")
	public String addProjectionReport(Model model) {
		return "generateReport/ProjectionReport";
	}

	@GetMapping("/MaturityStatusReportView")
	public String showmaturityPage(Model model) {
		return "generateReport/MaturityStatusReportPage";
	}

//	-----------------PAYROLL MANAGEMENT------------

	@GetMapping("/DesignationMasterPayroll")
	public String designationMaster(Model model) {
		return "payrollManagement/DesignationMaster";
	}

	@GetMapping("/DepartmentMasterPayroll")
	public String departmentMaster(Model model) {
		return "payrollManagement/DepartmentMaster";
	}

	@GetMapping("/EmployeeMasterPayroll")
	public String employeeMaster(Model model) {
		return "payrollManagement/EmployeeMaster";
	}

	@GetMapping("/EmployeeLeaveDetails")
	public String employeeLeaveDetails(Model model) {
		return "payrollManagement/EmployeeLeaveDetails";
	}

	@GetMapping("/SalarySetupMaster")
	public String salarySetupMaster(Model model) {
		return "payrollManagement/SalarySetupMaster";
	}

	@GetMapping("/HrmAppointmentLetter")
	public String hrmAppointmentLetter(Model model) {
		return "payrollManagement/HrmAppointmentLetter";
	}

	@GetMapping("/HrmOfferLetter")
	public String hrmOfferLetter(Model model) {
		return "payrollManagement/HrmOfferLetter";
	}

	@GetMapping("/OffDaySetting")
	public String offDaySetting(Model model) {
		return "payrollManagement/OffDaySetting";
	}

	@GetMapping("/LeaveAdjustment")
	public String leaveAdjustment(Model model) {
		return "payrollManagement/LeaveAdjustment";
	}

	@GetMapping("/HrmAttendance")
	public String hrmAttendance(Model model) {
		return "payrollManagement/HrmAttendance";
	}

	@GetMapping("/HrmSalaryGenerate")
	public String hrmSalaryGenerate(Model model) {
		return "payrollManagement/HrmSalaryGenerate";
	}

	@GetMapping("/HrmSalaryPayment")
	public String hrmSalaryPayment(Model model) {
		return "payrollManagement/HrmSalaryPayment";
	}

	@GetMapping("/HrmSalarySlipPrint")
	public String hrmSalarySlipPrint(Model model) {
		return "payrollManagement/HrmSalarySlipPrint";
	}

	@GetMapping("/AttendanceReport")
	public String attendanceReport(Model model) {
		return "payrollManagement/AttendanceReport";
	}

	@GetMapping("/HrmSalaryPaymentReport")
	public String hrmSalaryPaymentReport(Model model) {
		return "payrollManagement/HrmSalaryPaymentReport";
	}

	@GetMapping("/HRMEmployeeSearch")
	public String hRMEmployeeSearch(Model model) {
		return "payrollManagement/HRMEmployeeSearch";
	}

	@GetMapping("/HrmEmployeeIDCard")
	public String hrmEmployeeIDCard(Model model) {
		return "payrollManagement/HrmEmployeeIDCard";
	}
}
