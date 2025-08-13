package ATMmachineproject;

public interface ATMOperationInf {
	public void viewBalance();
    public void withdrawAmount(double withdrawAmount);
    public void depositAmount(double depositAmount );
    public  void viewMiniStatement();
}
