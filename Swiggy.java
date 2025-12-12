import java.util.*;
public class Swiggy{
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        System.out.println("WELCOME TO SWIGGY");
        System.out.println("-----------------");
        System.out.println("Hotels List\n1. Hotel Chola\n2. Hotel HMR\n3. SS Hyderabad Biriyani");
        System.out.println("Enter your Choice :");
        int hotel = sc.nextInt();
        System.out.println("You have selected...");
        Thread.sleep(2000);
        switch (hotel)
		{
            case 1: {
                System.out.println("Hotel Chola");
                System.out.println("WELCOME TO HOTEL CHOLA");
                Thread.sleep(1000);
                System.out.println("Thank you for choosing us !");
                Thread.sleep(1000);
                System.out.println("Please select your Favourite Food !");
                Thread.sleep(1500);
                System.out.println("1. Chicken Biriyani\n2. Mutton Biriyani\n3. Veg Biriyani");
                int food = sc.nextInt();

                switch (food) {
                    case 1: {
                        System.out.println("You Have Selected...");
                        Thread.sleep(1500);
                        System.out.println("CHICKEN BIRIYANI");
                        Thread.sleep(2000);
                        System.out.println("GREAT Choice !!!");
                        Thread.sleep(1000);
                        System.out.println("Price : Rs.150/- ");
                        int price = 150;
                        System.out.println("Enter the Quantity :");
                        int quantity = sc.nextInt();
                        System.out.println("Your Bill is Getting READY");
                        Thread.sleep(2000);
                        System.out.println("Your Total Bill Amount is :" + (quantity * price));
                        Thread.sleep(2000);
                        System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                        char confirmation = sc.next().charAt(0);

                        if (confirmation == 'Y' || confirmation == 'y') {
                            System.out.println("Your Order is CONFIRMING...1 Step Ahead !!!");
                            Thread.sleep(1500);
                            System.out.println("Redirecting to Payment");
                            Thread.sleep(3000);
                            System.out.println("Select the Payment Type");
                            Thread.sleep(1000);
                            System.out.println("1. UPI\n2. Debit Card\n3. Cash on Delivery");
                            int payment = sc.nextInt();

                            switch (payment) {
                                case 1: {
                                    System.out.println("1. Google Pay\n2. Paytm\n3. Phonepay");
                                    int pay = sc.nextInt();

                                    switch (pay) {
                                        case 1:
                                        case 2:
                                        case 3: {
                                            String method = (pay == 1) ? "Google Pay" : (pay == 2) ? "Paytm" : "Phonepay";
                                            System.out.println("Payment Via " + method);
                                            Thread.sleep(1000);
                                            System.out.println("Processing");
                                            Thread.sleep(3000);
                                            System.out.println("Amount to be Paid :" + (quantity * price));
                                            Thread.sleep(1000);
                                            System.out.println("1.PAY\n2. CANCEL ORDER");
                                            int pay_cancel = sc.nextInt();

                                            switch (pay_cancel) {
                                                case 1: {
                                                    System.out.println("Enter the OTP to Confirm the Order !");
                                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                                    System.out.println(sys_otp);
                                                    System.out.println("Enter the OTP :");
                                                    int otp = sc.nextInt();

                                                    if (otp == sys_otp) {
                                                        Thread.sleep(1000);
                                                        System.out.println("Verification on Progress...");
                                                        Thread.sleep(2000);
                                                        System.out.println("Verification Successful");
                                                        Thread.sleep(3000);
                                                        System.out.println("Payment Successful");
                                                        Thread.sleep(1000);
                                                        System.out.println("Your Order Placed Succcessfully :)");
                                                    } else {
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed :(");
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                                        Thread.sleep(1000);
                                                        System.out.println("Please TRY AGAIN !");
                                                    }
                                                    break;
                                                }
                                                case 2: {
                                                    System.out.println("Your Order has been CANCELLED. Thank You!");
                                                    break;
                                                }
                                            }
                                            break;
                                        }
                                    }
                                    break;
                                }

                                case 2: {
                                    System.out.println("You have choosed Debit Card Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You have saved 10% on Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You Total Bill will be : Rs. " + ((price * quantity) * 0.9) + "/-");
                                    Thread.sleep(1000);
                                    System.out.println("Enter your card credentials");
                                    int card = sc.nextInt();
                                    Thread.sleep(1000);
                                    System.out.println("Verifying Credentials...");
                                    Thread.sleep(3000);
                                    System.out.println("Verification Successful");
                                    Thread.sleep(1000);
                                    System.out.println("Enter the OTP to Confirm the Order !");
                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                    System.out.println(sys_otp);
                                    System.out.println("Enter the OTP :");
                                    int otp = sc.nextInt();

                                    if (otp == sys_otp) {
                                        Thread.sleep(1000);
                                        System.out.println("Verification on Progress...");
                                        Thread.sleep(2000);
                                        System.out.println("Verification Successful");
                                        Thread.sleep(3000);
                                        System.out.println("Payment Successful");
                                        Thread.sleep(1000);
                                        System.out.println("Your Order Placed Succcessfully :)");
                                    } else {
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed :(");
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                        Thread.sleep(1000);
                                        System.out.println("Please TRY AGAIN !");
                                    }
                                    break;
                                }

                                case 3: {
                                    System.out.println("Your Order is been Placing on CASH ON DELIVERY");
                                    Thread.sleep(1000);
                                    System.out.println("Note : Cash on Delivery Orders cannot be Cancelled or Refunded");
                                    Thread.sleep(1500);
                                    System.out.println("Are you still willing to place the ORDER?");
                                    Thread.sleep(1500);
                                    System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                                    char codConfirmation = sc.next().charAt(0);

                                    if (codConfirmation == 'Y' || codConfirmation == 'y') {
                                        System.out.println("Your Order is Confirmed");
                                        System.out.println("Enter the OTP to Confirm the Order !");
                                        int sys_otp = (int) (Math.random() * 2222 + 2222);
                                        System.out.println(sys_otp);
                                        System.out.println("Enter the OTP :");
                                        int otp = sc.nextInt();

                                        if (otp == sys_otp) {
                                            Thread.sleep(1000);
                                            System.out.println("Verification on Progress...");
                                            Thread.sleep(2000);
                                            System.out.println("Verification Successful");
                                            Thread.sleep(3000);
                                            System.out.println("Payment Successful");
                                            Thread.sleep(1000);
                                            System.out.println("Your Order Placed Succcessfully :)");
                                        } else {
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed :(");
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed : Due to INCORRECT OTP");
                                            Thread.sleep(1000);
                                            System.out.println("Please TRY AGAIN !");
                                        }
                                    } else {
                                        System.out.println("Your Order is CANCELLED. Thank You!");
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    }
					case 2: {
						System.out.println("You Have Selected...");
                        Thread.sleep(1500);
                        System.out.println("MUTTON BIRIYANI");
                        Thread.sleep(2000);
                        System.out.println("GREAT Choice !!!");
                        Thread.sleep(1000);
                        System.out.println("Price : Rs.250/- ");
                        int price = 250;
                        System.out.println("Enter the Quantity :");
                        int quantity = sc.nextInt();
                        System.out.println("Your Bill is Getting READY");
                        Thread.sleep(2000);
                        System.out.println("Your Total Bill Amount is :" + (quantity * price));
                        Thread.sleep(2000);
                        System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                        char confirmation = sc.next().charAt(0);

                        if (confirmation == 'Y' || confirmation == 'y') {
                            System.out.println("Your Order is CONFIRMING...1 Step Ahead !!!");
                            Thread.sleep(1500);
                            System.out.println("Redirecting to Payment");
                            Thread.sleep(3000);
                            System.out.println("Select the Payment Type");
                            Thread.sleep(1000);
                            System.out.println("1. UPI\n2. Debit Card\n3. Cash on Delivery");
                            int payment = sc.nextInt();

                            switch (payment) {
                                case 1: {
                                    System.out.println("1. Google Pay\n2. Paytm\n3. Phonepay");
                                    int pay = sc.nextInt();

                                    switch (pay) {
                                        case 1:
                                        case 2:
                                        case 3: {
                                            String method = (pay == 1) ? "Google Pay" : (pay == 2) ? "Paytm" : "Phonepay";
                                            System.out.println("Payment Via " + method);
                                            Thread.sleep(1000);
                                            System.out.println("Processing");
                                            Thread.sleep(3000);
                                            System.out.println("Amount to be Paid :" + (quantity * price));
                                            Thread.sleep(1000);
                                            System.out.println("1.PAY\n2. CANCEL ORDER");
                                            int pay_cancel = sc.nextInt();

                                            switch (pay_cancel) {
                                                case 1: {
                                                    System.out.println("Enter the OTP to Confirm the Order !");
                                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                                    System.out.println(sys_otp);
                                                    System.out.println("Enter the OTP :");
                                                    int otp = sc.nextInt();

                                                    if (otp == sys_otp) {
                                                        Thread.sleep(1000);
                                                        System.out.println("Verification on Progress...");
                                                        Thread.sleep(2000);
                                                        System.out.println("Verification Successful");
                                                        Thread.sleep(3000);
                                                        System.out.println("Payment Successful");
                                                        Thread.sleep(1000);
                                                        System.out.println("Your Order Placed Succcessfully :)");
                                                    } else {
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed :(");
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                                        Thread.sleep(1000);
                                                        System.out.println("Please TRY AGAIN !");
                                                    }
                                                    break;
                                                }
                                                case 2: {
                                                    System.out.println("Your Order has been CANCELLED. Thank You!");
                                                    break;
                                                }
                                            }
                                            break;
                                        }
                                    }
                                    break;
                                }

                                case 2: {
                                    System.out.println("You have choosed Debit Card Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You have saved 10% on Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You Total Bill will be : Rs. " + ((price * quantity) * 0.9) + "/-");
                                    Thread.sleep(1000);
                                    System.out.println("Enter your card credentials");
                                    int card = sc.nextInt();
                                    Thread.sleep(1000);
                                    System.out.println("Verifying Credentials...");
                                    Thread.sleep(3000);
                                    System.out.println("Verification Successful");
                                    Thread.sleep(1000);
                                    System.out.println("Enter the OTP to Confirm the Order !");
                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                    System.out.println(sys_otp);
                                    System.out.println("Enter the OTP :");
                                    int otp = sc.nextInt();

                                    if (otp == sys_otp) {
                                        Thread.sleep(1000);
                                        System.out.println("Verification on Progress...");
                                        Thread.sleep(2000);
                                        System.out.println("Verification Successful");
                                        Thread.sleep(3000);
                                        System.out.println("Payment Successful");
                                        Thread.sleep(1000);
                                        System.out.println("Your Order Placed Succcessfully :)");
                                    } else {
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed :(");
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                        Thread.sleep(1000);
                                        System.out.println("Please TRY AGAIN !");
                                    }
                                    break;
                                }

                                case 3: {
                                    System.out.println("Your Order is been Placing on CASH ON DELIVERY");
                                    Thread.sleep(1000);
                                    System.out.println("Note : Cash on Delivery Orders cannot be Cancelled or Refunded");
                                    Thread.sleep(1500);
                                    System.out.println("Are you still willing to place the ORDER?");
                                    Thread.sleep(1500);
                                    System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                                    char codConfirmation = sc.next().charAt(0);

                                    if (codConfirmation == 'Y' || codConfirmation == 'y') {
                                        System.out.println("Your Order is Confirmed");
                                        System.out.println("Enter the OTP to Confirm the Order !");
                                        int sys_otp = (int) (Math.random() * 2222 + 2222);
                                        System.out.println(sys_otp);
                                        System.out.println("Enter the OTP :");
                                        int otp = sc.nextInt();

                                        if (otp == sys_otp) {
                                            Thread.sleep(1000);
                                            System.out.println("Verification on Progress...");
                                            Thread.sleep(2000);
                                            System.out.println("Verification Successful");
                                            Thread.sleep(3000);
                                            System.out.println("Payment Successful");
                                            Thread.sleep(1000);
                                            System.out.println("Your Order Placed Succcessfully :)");
                                        } else {
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed :(");
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed : Due to INCORRECT OTP");
                                            Thread.sleep(1000);
                                            System.out.println("Please TRY AGAIN !");
                                        }
                                    } else {
                                        System.out.println("Your Order is CANCELLED. Thank You!");
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    }
					case 3: {
                        System.out.println("You Have Selected...");
                        Thread.sleep(1500);
                        System.out.println("VEG BIRIYANI");
                        Thread.sleep(2000);
                        System.out.println("GREAT Choice !!!");
                        Thread.sleep(1000);
                        System.out.println("Price : Rs.100/- ");
                        int price = 100;
                        System.out.println("Enter the Quantity :");
                        int quantity = sc.nextInt();
                        System.out.println("Your Bill is Getting READY");
                        Thread.sleep(2000);
                        System.out.println("Your Total Bill Amount is :" + (quantity * price));
                        Thread.sleep(2000);
                        System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                        char confirmation = sc.next().charAt(0);

                        if (confirmation == 'Y' || confirmation == 'y') {
                            System.out.println("Your Order is CONFIRMING...1 Step Ahead !!!");
                            Thread.sleep(1500);
                            System.out.println("Redirecting to Payment");
                            Thread.sleep(3000);
                            System.out.println("Select the Payment Type");
                            Thread.sleep(1000);
                            System.out.println("1. UPI\n2. Debit Card\n3. Cash on Delivery");
                            int payment = sc.nextInt();

                            switch (payment) {
                                case 1: {
                                    System.out.println("1. Google Pay\n2. Paytm\n3. Phonepay");
                                    int pay = sc.nextInt();

                                    switch (pay) {
                                        case 1:
                                        case 2:
                                        case 3: {
                                            String method = (pay == 1) ? "Google Pay" : (pay == 2) ? "Paytm" : "Phonepay";
                                            System.out.println("Payment Via " + method);
                                            Thread.sleep(1000);
                                            System.out.println("Processing");
                                            Thread.sleep(3000);
                                            System.out.println("Amount to be Paid :" + (quantity * price));
                                            Thread.sleep(1000);
                                            System.out.println("1.PAY\n2. CANCEL ORDER");
                                            int pay_cancel = sc.nextInt();

                                            switch (pay_cancel) {
                                                case 1: {
                                                    System.out.println("Enter the OTP to Confirm the Order !");
                                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                                    System.out.println(sys_otp);
                                                    System.out.println("Enter the OTP :");
                                                    int otp = sc.nextInt();

                                                    if (otp == sys_otp) {
                                                        Thread.sleep(1000);
                                                        System.out.println("Verification on Progress...");
                                                        Thread.sleep(2000);
                                                        System.out.println("Verification Successful");
                                                        Thread.sleep(3000);
                                                        System.out.println("Payment Successful");
                                                        Thread.sleep(1000);
                                                        System.out.println("Your Order Placed Succcessfully :)");
                                                    } else {
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed :(");
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                                        Thread.sleep(1000);
                                                        System.out.println("Please TRY AGAIN !");
                                                    }
                                                    break;
                                                }
                                                case 2: {
                                                    System.out.println("Your Order has been CANCELLED. Thank You!");
                                                    break;
                                                }
                                            }
                                            break;
                                        }
                                    }
                                    break;
                                }

                                case 2: {
                                    System.out.println("You have choosed Debit Card Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You have saved 10% on Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You Total Bill will be : Rs. " + ((price * quantity) * 0.9) + "/-");
                                    Thread.sleep(1000);
                                    System.out.println("Enter your card credentials");
                                    int card = sc.nextInt();
                                    Thread.sleep(1000);
                                    System.out.println("Verifying Credentials...");
                                    Thread.sleep(3000);
                                    System.out.println("Verification Successful");
                                    Thread.sleep(1000);
                                    System.out.println("Enter the OTP to Confirm the Order !");
                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                    System.out.println(sys_otp);
                                    System.out.println("Enter the OTP :");
                                    int otp = sc.nextInt();

                                    if (otp == sys_otp) {
                                        Thread.sleep(1000);
                                        System.out.println("Verification on Progress...");
                                        Thread.sleep(2000);
                                        System.out.println("Verification Successful");
                                        Thread.sleep(3000);
                                        System.out.println("Payment Successful");
                                        Thread.sleep(1000);
                                        System.out.println("Your Order Placed Succcessfully :)");
                                    } else {
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed :(");
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                        Thread.sleep(1000);
                                        System.out.println("Please TRY AGAIN !");
                                    }
                                    break;
                                }

                                case 3: {
                                    System.out.println("Your Order is been Placing on CASH ON DELIVERY");
                                    Thread.sleep(1000);
                                    System.out.println("Note : Cash on Delivery Orders cannot be Cancelled or Refunded");
                                    Thread.sleep(1500);
                                    System.out.println("Are you still willing to place the ORDER?");
                                    Thread.sleep(1500);
                                    System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                                    char codConfirmation = sc.next().charAt(0);

                                    if (codConfirmation == 'Y' || codConfirmation == 'y') {
                                        System.out.println("Your Order is Confirmed");
                                        System.out.println("Enter the OTP to Confirm the Order !");
                                        int sys_otp = (int) (Math.random() * 2222 + 2222);
                                        System.out.println(sys_otp);
                                        System.out.println("Enter the OTP :");
                                        int otp = sc.nextInt();

                                        if (otp == sys_otp) {
                                            Thread.sleep(1000);
                                            System.out.println("Verification on Progress...");
                                            Thread.sleep(2000);
                                            System.out.println("Verification Successful");
                                            Thread.sleep(3000);
                                            System.out.println("Payment Successful");
                                            Thread.sleep(1000);
                                            System.out.println("Your Order Placed Succcessfully :)");
                                        } else {
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed :(");
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed : Due to INCORRECT OTP");
                                            Thread.sleep(1000);
                                            System.out.println("Please TRY AGAIN !");
                                        }
                                    } else {
                                        System.out.println("Your Order is CANCELLED. Thank You!");
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            }
			case 2:{ //Hotel HMR
                System.out.println("Hotel HMR");
                System.out.println("WELCOME TO HOTEL HMR");
                Thread.sleep(1000);
                System.out.println("Thank you for choosing us !");
                Thread.sleep(1000);
                System.out.println("Please select your Favourite Food !");
                Thread.sleep(1500);
                System.out.println("1. Chicken Tandoori\n2. Mutton Kabab\n3. Veg Tikka");
                int food = sc.nextInt();

                switch (food) {
                    case 1: {
                        System.out.println("You Have Selected...");
                        Thread.sleep(1500);
                        System.out.println("CHICKEN TANDOORI");
                        Thread.sleep(2000);
                        System.out.println("GREAT Choice !!!");
                        Thread.sleep(1000);
                        System.out.println("Price : Rs.300/- ");
                        int price = 300;
                        System.out.println("Enter the Quantity :");
                        int quantity = sc.nextInt();
                        System.out.println("Your Bill is Getting READY");
                        Thread.sleep(2000);
                        System.out.println("Your Total Bill Amount is :" + (quantity * price));
                        Thread.sleep(2000);
                        System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                        char confirmation = sc.next().charAt(0);

                        if (confirmation == 'Y' || confirmation == 'y') {
                            System.out.println("Your Order is CONFIRMING...1 Step Ahead !!!");
                            Thread.sleep(1500);
                            System.out.println("Redirecting to Payment");
                            Thread.sleep(3000);
                            System.out.println("Select the Payment Type");
                            Thread.sleep(1000);
                            System.out.println("1. UPI\n2. Debit Card\n3. Cash on Delivery");
                            int payment = sc.nextInt();

                            switch (payment) {
                                case 1: {
                                    System.out.println("1. Google Pay\n2. Paytm\n3. Phonepay");
                                    int pay = sc.nextInt();

                                    switch (pay) {
                                        case 1:
                                        case 2:
                                        case 3: {
                                            String method = (pay == 1) ? "Google Pay" : (pay == 2) ? "Paytm" : "Phonepay";
                                            System.out.println("Payment Via " + method);
                                            Thread.sleep(1000);
                                            System.out.println("Processing");
                                            Thread.sleep(3000);
                                            System.out.println("Amount to be Paid :" + (quantity * price));
                                            Thread.sleep(1000);
                                            System.out.println("1.PAY\n2. CANCEL ORDER");
                                            int pay_cancel = sc.nextInt();

                                            switch (pay_cancel) {
                                                case 1: {
                                                    System.out.println("Enter the OTP to Confirm the Order !");
                                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                                    System.out.println(sys_otp);
                                                    System.out.println("Enter the OTP :");
                                                    int otp = sc.nextInt();

                                                    if (otp == sys_otp) {
                                                        Thread.sleep(1000);
                                                        System.out.println("Verification on Progress...");
                                                        Thread.sleep(2000);
                                                        System.out.println("Verification Successful");
                                                        Thread.sleep(3000);
                                                        System.out.println("Payment Successful");
                                                        Thread.sleep(1000);
                                                        System.out.println("Your Order Placed Succcessfully :)");
                                                    } else {
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed :(");
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                                        Thread.sleep(1000);
                                                        System.out.println("Please TRY AGAIN !");
                                                    }
                                                    break;
                                                }
                                                case 2: {
                                                    System.out.println("Your Order has been CANCELLED. Thank You!");
                                                    break;
                                                }
                                            }
                                            break;
                                        }
                                    }
                                    break;
                                }

                                case 2: {
                                    System.out.println("You have choosed Debit Card Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You have saved 10% on Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You Total Bill will be : Rs. " + ((price * quantity) * 0.9) + "/-");
                                    Thread.sleep(1000);
                                    System.out.println("Enter your card credentials");
                                    int card = sc.nextInt();
                                    Thread.sleep(1000);
                                    System.out.println("Verifying Credentials...");
                                    Thread.sleep(3000);
                                    System.out.println("Verification Successful");
                                    Thread.sleep(1000);
                                    System.out.println("Enter the OTP to Confirm the Order !");
                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                    System.out.println(sys_otp);
                                    System.out.println("Enter the OTP :");
                                    int otp = sc.nextInt();

                                    if (otp == sys_otp) {
                                        Thread.sleep(1000);
                                        System.out.println("Verification on Progress...");
                                        Thread.sleep(2000);
                                        System.out.println("Verification Successful");
                                        Thread.sleep(3000);
                                        System.out.println("Payment Successful");
                                        Thread.sleep(1000);
                                        System.out.println("Your Order Placed Succcessfully :)");
                                    } else {
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed :(");
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                        Thread.sleep(1000);
                                        System.out.println("Please TRY AGAIN !");
                                    }
                                    break;
                                }

                                case 3: {
                                    System.out.println("Your Order is been Placing on CASH ON DELIVERY");
                                    Thread.sleep(1000);
                                    System.out.println("Note : Cash on Delivery Orders cannot be Cancelled or Refunded");
                                    Thread.sleep(1500);
                                    System.out.println("Are you still willing to place the ORDER?");
                                    Thread.sleep(1500);
                                    System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                                    char codConfirmation = sc.next().charAt(0);

                                    if (codConfirmation == 'Y' || codConfirmation == 'y') {
                                        System.out.println("Your Order is Confirmed");
                                        System.out.println("Enter the OTP to Confirm the Order !");
                                        int sys_otp = (int) (Math.random() * 2222 + 2222);
                                        System.out.println(sys_otp);
                                        System.out.println("Enter the OTP :");
                                        int otp = sc.nextInt();

                                        if (otp == sys_otp) {
                                            Thread.sleep(1000);
                                            System.out.println("Verification on Progress...");
                                            Thread.sleep(2000);
                                            System.out.println("Verification Successful");
                                            Thread.sleep(3000);
                                            System.out.println("Payment Successful");
                                            Thread.sleep(1000);
                                            System.out.println("Your Order Placed Succcessfully :)");
                                        } else {
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed :(");
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed : Due to INCORRECT OTP");
                                            Thread.sleep(1000);
                                            System.out.println("Please TRY AGAIN !");
                                        }
                                    } else {
                                        System.out.println("Your Order is CANCELLED. Thank You!");
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    }
					case 2: {
						System.out.println("You Have Selected...");
                        Thread.sleep(1500);
                        System.out.println("MUTTON KABAB");
                        Thread.sleep(2000);
                        System.out.println("GREAT Choice !!!");
                        Thread.sleep(1000);
                        System.out.println("Price : Rs.400/- ");
                        int price = 400;
                        System.out.println("Enter the Quantity :");
                        int quantity = sc.nextInt();
                        System.out.println("Your Bill is Getting READY");
                        Thread.sleep(2000);
                        System.out.println("Your Total Bill Amount is :" + (quantity * price));
                        Thread.sleep(2000);
                        System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                        char confirmation = sc.next().charAt(0);

                        if (confirmation == 'Y' || confirmation == 'y') {
                            System.out.println("Your Order is CONFIRMING...1 Step Ahead !!!");
                            Thread.sleep(1500);
                            System.out.println("Redirecting to Payment");
                            Thread.sleep(3000);
                            System.out.println("Select the Payment Type");
                            Thread.sleep(1000);
                            System.out.println("1. UPI\n2. Debit Card\n3. Cash on Delivery");
                            int payment = sc.nextInt();

                            switch (payment) {
                                case 1: {
                                    System.out.println("1. Google Pay\n2. Paytm\n3. Phonepay");
                                    int pay = sc.nextInt();

                                    switch (pay) {
                                        case 1:
                                        case 2:
                                        case 3: {
                                            String method = (pay == 1) ? "Google Pay" : (pay == 2) ? "Paytm" : "Phonepay";
                                            System.out.println("Payment Via " + method);
                                            Thread.sleep(1000);
                                            System.out.println("Processing");
                                            Thread.sleep(3000);
                                            System.out.println("Amount to be Paid :" + (quantity * price));
                                            Thread.sleep(1000);
                                            System.out.println("1.PAY\n2. CANCEL ORDER");
                                            int pay_cancel = sc.nextInt();

                                            switch (pay_cancel) {
                                                case 1: {
                                                    System.out.println("Enter the OTP to Confirm the Order !");
                                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                                    System.out.println(sys_otp);
                                                    System.out.println("Enter the OTP :");
                                                    int otp = sc.nextInt();

                                                    if (otp == sys_otp) {
                                                        Thread.sleep(1000);
                                                        System.out.println("Verification on Progress...");
                                                        Thread.sleep(2000);
                                                        System.out.println("Verification Successful");
                                                        Thread.sleep(3000);
                                                        System.out.println("Payment Successful");
                                                        Thread.sleep(1000);
                                                        System.out.println("Your Order Placed Succcessfully :)");
                                                    } else {
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed :(");
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                                        Thread.sleep(1000);
                                                        System.out.println("Please TRY AGAIN !");
                                                    }
                                                    break;
                                                }
                                                case 2: {
                                                    System.out.println("Your Order has been CANCELLED. Thank You!");
                                                    break;
                                                }
                                            }
                                            break;
                                        }
                                    }
                                    break;
                                }

                                case 2: {
                                    System.out.println("You have choosed Debit Card Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You have saved 10% on Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You Total Bill will be : Rs. " + ((price * quantity) * 0.9) + "/-");
                                    Thread.sleep(1000);
                                    System.out.println("Enter your card credentials");
                                    int card = sc.nextInt();
                                    Thread.sleep(1000);
                                    System.out.println("Verifying Credentials...");
                                    Thread.sleep(3000);
                                    System.out.println("Verification Successful");
                                    Thread.sleep(1000);
                                    System.out.println("Enter the OTP to Confirm the Order !");
                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                    System.out.println(sys_otp);
                                    System.out.println("Enter the OTP :");
                                    int otp = sc.nextInt();

                                    if (otp == sys_otp) {
                                        Thread.sleep(1000);
                                        System.out.println("Verification on Progress...");
                                        Thread.sleep(2000);
                                        System.out.println("Verification Successful");
                                        Thread.sleep(3000);
                                        System.out.println("Payment Successful");
                                        Thread.sleep(1000);
                                        System.out.println("Your Order Placed Succcessfully :)");
                                    } else {
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed :(");
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                        Thread.sleep(1000);
                                        System.out.println("Please TRY AGAIN !");
                                    }
                                    break;
                                }

                                case 3: {
                                    System.out.println("Your Order is been Placing on CASH ON DELIVERY");
                                    Thread.sleep(1000);
                                    System.out.println("Note : Cash on Delivery Orders cannot be Cancelled or Refunded");
                                    Thread.sleep(1500);
                                    System.out.println("Are you still willing to place the ORDER?");
                                    Thread.sleep(1500);
                                    System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                                    char codConfirmation = sc.next().charAt(0);

                                    if (codConfirmation == 'Y' || codConfirmation == 'y') {
                                        System.out.println("Your Order is Confirmed");
                                        System.out.println("Enter the OTP to Confirm the Order !");
                                        int sys_otp = (int) (Math.random() * 2222 + 2222);
                                        System.out.println(sys_otp);
                                        System.out.println("Enter the OTP :");
                                        int otp = sc.nextInt();

                                        if (otp == sys_otp) {
                                            Thread.sleep(1000);
                                            System.out.println("Verification on Progress...");
                                            Thread.sleep(2000);
                                            System.out.println("Verification Successful");
                                            Thread.sleep(3000);
                                            System.out.println("Payment Successful");
                                            Thread.sleep(1000);
                                            System.out.println("Your Order Placed Succcessfully :)");
                                        } else {
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed :(");
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed : Due to INCORRECT OTP");
                                            Thread.sleep(1000);
                                            System.out.println("Please TRY AGAIN !");
                                        }
                                    } else {
                                        System.out.println("Your Order is CANCELLED. Thank You!");
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    }
					case 3: {
                        System.out.println("You Have Selected...");
                        Thread.sleep(1500);
                        System.out.println("VEG TIKKA");
                        Thread.sleep(2000);
                        System.out.println("GREAT Choice !!!");
                        Thread.sleep(1000);
                        System.out.println("Price : Rs.200/- ");
                        int price = 200;
                        System.out.println("Enter the Quantity :");
                        int quantity = sc.nextInt();
                        System.out.println("Your Bill is Getting READY");
                        Thread.sleep(2000);
                        System.out.println("Your Total Bill Amount is :" + (quantity * price));
                        Thread.sleep(2000);
                        System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                        char confirmation = sc.next().charAt(0);

                        if (confirmation == 'Y' || confirmation == 'y') {
                            System.out.println("Your Order is CONFIRMING...1 Step Ahead !!!");
                            Thread.sleep(1500);
                            System.out.println("Redirecting to Payment");
                            Thread.sleep(3000);
                            System.out.println("Select the Payment Type");
                            Thread.sleep(1000);
                            System.out.println("1. UPI\n2. Debit Card\n3. Cash on Delivery");
                            int payment = sc.nextInt();

                            switch (payment) {
                                case 1: {
                                    System.out.println("1. Google Pay\n2. Paytm\n3. Phonepay");
                                    int pay = sc.nextInt();

                                    switch (pay) {
                                        case 1:
                                        case 2:
                                        case 3: {
                                            String method = (pay == 1) ? "Google Pay" : (pay == 2) ? "Paytm" : "Phonepay";
                                            System.out.println("Payment Via " + method);
                                            Thread.sleep(1000);
                                            System.out.println("Processing");
                                            Thread.sleep(3000);
                                            System.out.println("Amount to be Paid :" + (quantity * price));
                                            Thread.sleep(1000);
                                            System.out.println("1.PAY\n2. CANCEL ORDER");
                                            int pay_cancel = sc.nextInt();

                                            switch (pay_cancel) {
                                                case 1: {
                                                    System.out.println("Enter the OTP to Confirm the Order !");
                                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                                    System.out.println(sys_otp);
                                                    System.out.println("Enter the OTP :");
                                                    int otp = sc.nextInt();

                                                    if (otp == sys_otp) {
                                                        Thread.sleep(1000);
                                                        System.out.println("Verification on Progress...");
                                                        Thread.sleep(2000);
                                                        System.out.println("Verification Successful");
                                                        Thread.sleep(3000);
                                                        System.out.println("Payment Successful");
                                                        Thread.sleep(1000);
                                                        System.out.println("Your Order Placed Succcessfully :)");
                                                    } else {
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed :(");
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                                        Thread.sleep(1000);
                                                        System.out.println("Please TRY AGAIN !");
                                                    }
                                                    break;
                                                }
                                                case 2: {
                                                    System.out.println("Your Order has been CANCELLED. Thank You!");
                                                    break;
                                                }
                                            }
                                            break;
                                        }
                                    }
                                    break;
                                }

                                case 2: {
                                    System.out.println("You have choosed Debit Card Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You have saved 10% on Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You Total Bill will be : Rs. " + ((price * quantity) * 0.9) + "/-");
                                    Thread.sleep(1000);
                                    System.out.println("Enter your card credentials");
                                    int card = sc.nextInt();
                                    Thread.sleep(1000);
                                    System.out.println("Verifying Credentials...");
                                    Thread.sleep(3000);
                                    System.out.println("Verification Successful");
                                    Thread.sleep(1000);
                                    System.out.println("Enter the OTP to Confirm the Order !");
                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                    System.out.println(sys_otp);
                                    System.out.println("Enter the OTP :");
                                    int otp = sc.nextInt();

                                    if (otp == sys_otp) {
                                        Thread.sleep(1000);
                                        System.out.println("Verification on Progress...");
                                        Thread.sleep(2000);
                                        System.out.println("Verification Successful");
                                        Thread.sleep(3000);
                                        System.out.println("Payment Successful");
                                        Thread.sleep(1000);
                                        System.out.println("Your Order Placed Succcessfully :)");
                                    } else {
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed :(");
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                        Thread.sleep(1000);
                                        System.out.println("Please TRY AGAIN !");
                                    }
                                    break;
                                }

                                case 3: {
                                    System.out.println("Your Order is been Placing on CASH ON DELIVERY");
                                    Thread.sleep(1000);
                                    System.out.println("Note : Cash on Delivery Orders cannot be Cancelled or Refunded");
                                    Thread.sleep(1500);
                                    System.out.println("Are you still willing to place the ORDER?");
                                    Thread.sleep(1500);
                                    System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                                    char codConfirmation = sc.next().charAt(0);

                                    if (codConfirmation == 'Y' || codConfirmation == 'y') {
                                        System.out.println("Your Order is Confirmed");
                                        System.out.println("Enter the OTP to Confirm the Order !");
                                        int sys_otp = (int) (Math.random() * 2222 + 2222);
                                        System.out.println(sys_otp);
                                        System.out.println("Enter the OTP :");
                                        int otp = sc.nextInt();

                                        if (otp == sys_otp) {
                                            Thread.sleep(1000);
                                            System.out.println("Verification on Progress...");
                                            Thread.sleep(2000);
                                            System.out.println("Verification Successful");
                                            Thread.sleep(3000);
                                            System.out.println("Payment Successful");
                                            Thread.sleep(1000);
                                            System.out.println("Your Order Placed Succcessfully :)");
                                        } else {
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed :(");
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed : Due to INCORRECT OTP");
                                            Thread.sleep(1000);
                                            System.out.println("Please TRY AGAIN !");
                                        }
                                    } else {
                                        System.out.println("Your Order is CANCELLED. Thank You!");
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            }
		case 3:{ 
				System.out.println("SS Hyderabad Biriyani");  //SS Hyderabad Biriyani
                System.out.println("WELCOME TO SS Hyderabad Biriyani");
                Thread.sleep(1000);
                System.out.println("Thank you for choosing us !");
                Thread.sleep(1000);
                System.out.println("Please select your Favourite Food !");
                Thread.sleep(1500);
                System.out.println("1. Alpham Chicken\n2. Mutton Manchurian\n3. Butter Naan");
                int food = sc.nextInt();

                switch (food) {
                    case 1: {
                        System.out.println("You Have Selected...");
                        Thread.sleep(1500);
                        System.out.println("ALPHAM CHICKEN");
                        Thread.sleep(2000);
                        System.out.println("GREAT Choice !!!");
                        Thread.sleep(1000);
                        System.out.println("Price : Rs.300/- ");
                        int price = 300;
                        System.out.println("Enter the Quantity :");
                        int quantity = sc.nextInt();
                        System.out.println("Your Bill is Getting READY");
                        Thread.sleep(2000);
                        System.out.println("Your Total Bill Amount is :" + (quantity * price));
                        Thread.sleep(2000);
                        System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                        char confirmation = sc.next().charAt(0);

                        if (confirmation == 'Y' || confirmation == 'y') {
                            System.out.println("Your Order is CONFIRMING...1 Step Ahead !!!");
                            Thread.sleep(1500);
                            System.out.println("Redirecting to Payment");
                            Thread.sleep(3000);
                            System.out.println("Select the Payment Type");
                            Thread.sleep(1000);
                            System.out.println("1. UPI\n2. Debit Card\n3. Cash on Delivery");
                            int payment = sc.nextInt();

                            switch (payment) {
                                case 1: {
                                    System.out.println("1. Google Pay\n2. Paytm\n3. Phonepay");
                                    int pay = sc.nextInt();

                                    switch (pay) {
                                        case 1:
                                        case 2:
                                        case 3: {
                                            String method = (pay == 1) ? "Google Pay" : (pay == 2) ? "Paytm" : "Phonepay";
                                            System.out.println("Payment Via " + method);
                                            Thread.sleep(1000);
                                            System.out.println("Processing");
                                            Thread.sleep(3000);
                                            System.out.println("Amount to be Paid :" + (quantity * price));
                                            Thread.sleep(1000);
                                            System.out.println("1.PAY\n2. CANCEL ORDER");
                                            int pay_cancel = sc.nextInt();

                                            switch (pay_cancel) {
                                                case 1: {
                                                    System.out.println("Enter the OTP to Confirm the Order !");
                                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                                    System.out.println(sys_otp);
                                                    System.out.println("Enter the OTP :");
                                                    int otp = sc.nextInt();

                                                    if (otp == sys_otp) {
                                                        Thread.sleep(1000);
                                                        System.out.println("Verification on Progress...");
                                                        Thread.sleep(2000);
                                                        System.out.println("Verification Successful");
                                                        Thread.sleep(3000);
                                                        System.out.println("Payment Successful");
                                                        Thread.sleep(1000);
                                                        System.out.println("Your Order Placed Succcessfully :)");
                                                    } else {
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed :(");
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                                        Thread.sleep(1000);
                                                        System.out.println("Please TRY AGAIN !");
                                                    }
                                                    break;
                                                }
                                                case 2: {
                                                    System.out.println("Your Order has been CANCELLED. Thank You!");
                                                    break;
                                                }
                                            }
                                            break;
                                        }
                                    }
                                    break;
                                }

                                case 2: {
                                    System.out.println("You have choosed Debit Card Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You have saved 10% on Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You Total Bill will be : Rs. " + ((price * quantity) * 0.9) + "/-");
                                    Thread.sleep(1000);
                                    System.out.println("Enter your card credentials");
                                    int card = sc.nextInt();
                                    Thread.sleep(1000);
                                    System.out.println("Verifying Credentials...");
                                    Thread.sleep(3000);
                                    System.out.println("Verification Successful");
                                    Thread.sleep(1000);
                                    System.out.println("Enter the OTP to Confirm the Order !");
                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                    System.out.println(sys_otp);
                                    System.out.println("Enter the OTP :");
                                    int otp = sc.nextInt();

                                    if (otp == sys_otp) {
                                        Thread.sleep(1000);
                                        System.out.println("Verification on Progress...");
                                        Thread.sleep(2000);
                                        System.out.println("Verification Successful");
                                        Thread.sleep(3000);
                                        System.out.println("Payment Successful");
                                        Thread.sleep(1000);
                                        System.out.println("Your Order Placed Succcessfully :)");
                                    } else {
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed :(");
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                        Thread.sleep(1000);
                                        System.out.println("Please TRY AGAIN !");
                                    }
                                    break;
                                }

                                case 3: {
                                    System.out.println("Your Order is been Placing on CASH ON DELIVERY");
                                    Thread.sleep(1000);
                                    System.out.println("Note : Cash on Delivery Orders cannot be Cancelled or Refunded");
                                    Thread.sleep(1500);
                                    System.out.println("Are you still willing to place the ORDER?");
                                    Thread.sleep(1500);
                                    System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                                    char codConfirmation = sc.next().charAt(0);

                                    if (codConfirmation == 'Y' || codConfirmation == 'y') {
                                        System.out.println("Your Order is Confirmed");
                                        System.out.println("Enter the OTP to Confirm the Order !");
                                        int sys_otp = (int) (Math.random() * 2222 + 2222);
                                        System.out.println(sys_otp);
                                        System.out.println("Enter the OTP :");
                                        int otp = sc.nextInt();

                                        if (otp == sys_otp) {
                                            Thread.sleep(1000);
                                            System.out.println("Verification on Progress...");
                                            Thread.sleep(2000);
                                            System.out.println("Verification Successful");
                                            Thread.sleep(3000);
                                            System.out.println("Payment Successful");
                                            Thread.sleep(1000);
                                            System.out.println("Your Order Placed Succcessfully :)");
                                        } else {
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed :(");
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed : Due to INCORRECT OTP");
                                            Thread.sleep(1000);
                                            System.out.println("Please TRY AGAIN !");
                                        }
                                    } else {
                                        System.out.println("Your Order is CANCELLED. Thank You!");
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    }
					case 2: {
						System.out.println("You Have Selected...");
                        Thread.sleep(1500);
                        System.out.println("MUTTON MANCHURIAN");
                        Thread.sleep(2000);
                        System.out.println("GREAT Choice !!!");
                        Thread.sleep(1000);
                        System.out.println("Price : Rs.400/- ");
                        int price = 400;
                        System.out.println("Enter the Quantity :");
                        int quantity = sc.nextInt();
                        System.out.println("Your Bill is Getting READY");
                        Thread.sleep(2000);
                        System.out.println("Your Total Bill Amount is :" + (quantity * price));
                        Thread.sleep(2000);
                        System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                        char confirmation = sc.next().charAt(0);

                        if (confirmation == 'Y' || confirmation == 'y') {
                            System.out.println("Your Order is CONFIRMING...1 Step Ahead !!!");
                            Thread.sleep(1500);
                            System.out.println("Redirecting to Payment");
                            Thread.sleep(3000);
                            System.out.println("Select the Payment Type");
                            Thread.sleep(1000);
                            System.out.println("1. UPI\n2. Debit Card\n3. Cash on Delivery");
                            int payment = sc.nextInt();

                            switch (payment) {
                                case 1: {
                                    System.out.println("1. Google Pay\n2. Paytm\n3. Phonepay");
                                    int pay = sc.nextInt();

                                    switch (pay) {
                                        case 1:
                                        case 2:
                                        case 3: {
                                            String method = (pay == 1) ? "Google Pay" : (pay == 2) ? "Paytm" : "Phonepay";
                                            System.out.println("Payment Via " + method);
                                            Thread.sleep(1000);
                                            System.out.println("Processing");
                                            Thread.sleep(3000);
                                            System.out.println("Amount to be Paid :" + (quantity * price));
                                            Thread.sleep(1000);
                                            System.out.println("1.PAY\n2. CANCEL ORDER");
                                            int pay_cancel = sc.nextInt();

                                            switch (pay_cancel) {
                                                case 1: {
                                                    System.out.println("Enter the OTP to Confirm the Order !");
                                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                                    System.out.println(sys_otp);
                                                    System.out.println("Enter the OTP :");
                                                    int otp = sc.nextInt();

                                                    if (otp == sys_otp) {
                                                        Thread.sleep(1000);
                                                        System.out.println("Verification on Progress...");
                                                        Thread.sleep(2000);
                                                        System.out.println("Verification Successful");
                                                        Thread.sleep(3000);
                                                        System.out.println("Payment Successful");
                                                        Thread.sleep(1000);
                                                        System.out.println("Your Order Placed Succcessfully :)");
                                                    } else {
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed :(");
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                                        Thread.sleep(1000);
                                                        System.out.println("Please TRY AGAIN !");
                                                    }
                                                    break;
                                                }
                                                case 2: {
                                                    System.out.println("Your Order has been CANCELLED. Thank You!");
                                                    break;
                                                }
                                            }
                                            break;
                                        }
                                    }
                                    break;
                                }

                                case 2: {
                                    System.out.println("You have choosed Debit Card Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You have saved 10% on Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You Total Bill will be : Rs. " + ((price * quantity) * 0.9) + "/-");
                                    Thread.sleep(1000);
                                    System.out.println("Enter your card credentials");
                                    int card = sc.nextInt();
                                    Thread.sleep(1000);
                                    System.out.println("Verifying Credentials...");
                                    Thread.sleep(3000);
                                    System.out.println("Verification Successful");
                                    Thread.sleep(1000);
                                    System.out.println("Enter the OTP to Confirm the Order !");
                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                    System.out.println(sys_otp);
                                    System.out.println("Enter the OTP :");
                                    int otp = sc.nextInt();

                                    if (otp == sys_otp) {
                                        Thread.sleep(1000);
                                        System.out.println("Verification on Progress...");
                                        Thread.sleep(2000);
                                        System.out.println("Verification Successful");
                                        Thread.sleep(3000);
                                        System.out.println("Payment Successful");
                                        Thread.sleep(1000);
                                        System.out.println("Your Order Placed Succcessfully :)");
                                    } else {
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed :(");
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                        Thread.sleep(1000);
                                        System.out.println("Please TRY AGAIN !");
                                    }
                                    break;
                                }

                                case 3: {
                                    System.out.println("Your Order is been Placing on CASH ON DELIVERY");
                                    Thread.sleep(1000);
                                    System.out.println("Note : Cash on Delivery Orders cannot be Cancelled or Refunded");
                                    Thread.sleep(1500);
                                    System.out.println("Are you still willing to place the ORDER?");
                                    Thread.sleep(1500);
                                    System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                                    char codConfirmation = sc.next().charAt(0);

                                    if (codConfirmation == 'Y' || codConfirmation == 'y') {
                                        System.out.println("Your Order is Confirmed");
                                        System.out.println("Enter the OTP to Confirm the Order !");
                                        int sys_otp = (int) (Math.random() * 2222 + 2222);
                                        System.out.println(sys_otp);
                                        System.out.println("Enter the OTP :");
                                        int otp = sc.nextInt();

                                        if (otp == sys_otp) {
                                            Thread.sleep(1000);
                                            System.out.println("Verification on Progress...");
                                            Thread.sleep(2000);
                                            System.out.println("Verification Successful");
                                            Thread.sleep(3000);
                                            System.out.println("Payment Successful");
                                            Thread.sleep(1000);
                                            System.out.println("Your Order Placed Succcessfully :)");
                                        } else {
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed :(");
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed : Due to INCORRECT OTP");
                                            Thread.sleep(1000);
                                            System.out.println("Please TRY AGAIN !");
                                        }
                                    } else {
                                        System.out.println("Your Order is CANCELLED. Thank You!");
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    }
					case 3: {
                        System.out.println("You Have Selected...");
                        Thread.sleep(1500);
                        System.out.println("BUTTER NAAN");
                        Thread.sleep(2000);
                        System.out.println("GREAT Choice !!!");
                        Thread.sleep(1000);
                        System.out.println("Price : Rs.150/- ");
                        int price = 150;
                        System.out.println("Enter the Quantity :");
                        int quantity = sc.nextInt();
                        System.out.println("Your Bill is Getting READY");
                        Thread.sleep(2000);
                        System.out.println("Your Total Bill Amount is :" + (quantity * price));
                        Thread.sleep(2000);
                        System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                        char confirmation = sc.next().charAt(0);

                        if (confirmation == 'Y' || confirmation == 'y') {
                            System.out.println("Your Order is CONFIRMING...1 Step Ahead !!!");
                            Thread.sleep(1500);
                            System.out.println("Redirecting to Payment");
                            Thread.sleep(3000);
                            System.out.println("Select the Payment Type");
                            Thread.sleep(1000);
                            System.out.println("1. UPI\n2. Debit Card\n3. Cash on Delivery");
                            int payment = sc.nextInt();

                            switch (payment) {
                                case 1: {
                                    System.out.println("1. Google Pay\n2. Paytm\n3. Phonepay");
                                    int pay = sc.nextInt();

                                    switch (pay) {
                                        case 1:
                                        case 2:
                                        case 3: {
                                            String method = (pay == 1) ? "Google Pay" : (pay == 2) ? "Paytm" : "Phonepay";
                                            System.out.println("Payment Via " + method);
                                            Thread.sleep(1000);
                                            System.out.println("Processing");
                                            Thread.sleep(3000);
                                            System.out.println("Amount to be Paid :" + (quantity * price));
                                            Thread.sleep(1000);
                                            System.out.println("1.PAY\n2. CANCEL ORDER");
                                            int pay_cancel = sc.nextInt();

                                            switch (pay_cancel) {
                                                case 1: {
                                                    System.out.println("Enter the OTP to Confirm the Order !");
                                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                                    System.out.println(sys_otp);
                                                    System.out.println("Enter the OTP :");
                                                    int otp = sc.nextInt();

                                                    if (otp == sys_otp) {
                                                        Thread.sleep(1000);
                                                        System.out.println("Verification on Progress...");
                                                        Thread.sleep(2000);
                                                        System.out.println("Verification Successful");
                                                        Thread.sleep(3000);
                                                        System.out.println("Payment Successful");
                                                        Thread.sleep(1000);
                                                        System.out.println("Your Order Placed Succcessfully :)");
                                                    } else {
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed :(");
                                                        Thread.sleep(1000);
                                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                                        Thread.sleep(1000);
                                                        System.out.println("Please TRY AGAIN !");
                                                    }
                                                    break;
                                                }
                                                case 2: {
                                                    System.out.println("Your Order has been CANCELLED. Thank You!");
                                                    break;
                                                }
                                            }
                                            break;
                                        }
                                    }
                                    break;
                                }

                                case 2: {
                                    System.out.println("You have choosed Debit Card Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You have saved 10% on Payment");
                                    Thread.sleep(1000);
                                    System.out.println("You Total Bill will be : Rs. " + ((price * quantity) * 0.9) + "/-");
                                    Thread.sleep(1000);
                                    System.out.println("Enter your card credentials");
                                    int card = sc.nextInt();
                                    Thread.sleep(1000);
                                    System.out.println("Verifying Credentials...");
                                    Thread.sleep(3000);
                                    System.out.println("Verification Successful");
                                    Thread.sleep(1000);
                                    System.out.println("Enter the OTP to Confirm the Order !");
                                    int sys_otp = (int) (Math.random() * 2222 + 2222);
                                    System.out.println(sys_otp);
                                    System.out.println("Enter the OTP :");
                                    int otp = sc.nextInt();

                                    if (otp == sys_otp) {
                                        Thread.sleep(1000);
                                        System.out.println("Verification on Progress...");
                                        Thread.sleep(2000);
                                        System.out.println("Verification Successful");
                                        Thread.sleep(3000);
                                        System.out.println("Payment Successful");
                                        Thread.sleep(1000);
                                        System.out.println("Your Order Placed Succcessfully :)");
                                    } else {
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed :(");
                                        Thread.sleep(1000);
                                        System.out.println("Payment Failed : Due to INCORRECT OTP");
                                        Thread.sleep(1000);
                                        System.out.println("Please TRY AGAIN !");
                                    }
                                    break;
                                }

                                case 3: {
                                    System.out.println("Your Order is been Placing on CASH ON DELIVERY");
                                    Thread.sleep(1000);
                                    System.out.println("Note : Cash on Delivery Orders cannot be Cancelled or Refunded");
                                    Thread.sleep(1500);
                                    System.out.println("Are you still willing to place the ORDER?");
                                    Thread.sleep(1500);
                                    System.out.println("Enter Y to CONFIRM Your Order :) OR Enter N to CANCEL Your Order :(");
                                    char codConfirmation = sc.next().charAt(0);

                                    if (codConfirmation == 'Y' || codConfirmation == 'y') {
                                        System.out.println("Your Order is Confirmed");
                                        System.out.println("Enter the OTP to Confirm the Order !");
                                        int sys_otp = (int) (Math.random() * 2222 + 2222);
                                        System.out.println(sys_otp);
                                        System.out.println("Enter the OTP :");
                                        int otp = sc.nextInt();

                                        if (otp == sys_otp) {
                                            Thread.sleep(1000);
                                            System.out.println("Verification on Progress...");
                                            Thread.sleep(2000);
                                            System.out.println("Verification Successful");
                                            Thread.sleep(3000);
                                            System.out.println("Payment Successful");
                                            Thread.sleep(1000);
                                            System.out.println("Your Order Placed Succcessfully :)");
                                        } else {
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed :(");
                                            Thread.sleep(1000);
                                            System.out.println("Payment Failed : Due to INCORRECT OTP");
                                            Thread.sleep(1000);
                                            System.out.println("Please TRY AGAIN !");
                                        }
                                    } else {
                                        System.out.println("Your Order is CANCELLED. Thank You!");
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    }
                }
                break;
		}
		}
	}
}