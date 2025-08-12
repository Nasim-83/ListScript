package Enums;

public class ApplicationProcessor {
	
	public void processApplica(ApplicationStatus status)
	{
		switch (status) {
		case SUCCESS: System.out.println("success");
		break;
		case FAUILURE: System.out.println("failure");
		break;
		case RUNNING: System.out.println("running");
		break;
		case INPROGRESS: System.out.println("in-progress");
		break;
		case DONE: System.out.println("done");
		break;
		default:
			System.out.println("correct choise select");
			
		}
	}

}
