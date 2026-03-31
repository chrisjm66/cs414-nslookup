// Chris Mangan - CS414
package edu.monmouth.networkutility;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class NetworkUtility {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();  // display option for user
            int choice = getUserChoice();

            // based on their choice execute appropriate method which handles all exceptions 
            switch (choice) {
                case 1 -> resolveDomainNameToIP();
                case 2 -> getDNSnameForIP();
                case 3 -> displayLocalHostInfo();
                case 4 -> checkReachability();
                case 5 -> {
                    System.out.println("Exiting program");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Network Utility Tool ---");
        System.out.println("1. Resolve Domain Name to IP");
        System.out.println("2. Retrieve DNS name given IP");
        System.out.println("3. Display Local Host Info");
        System.out.println("4. Determine Reachability");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    private static int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1; // Invalid input
        }
    }

    private static void resolveDomainNameToIP() {
    	// prompt & retrieve domain name
    	System.out.println("Enter the domain name you would like to resolve: ");
    	String domainName = scanner.nextLine();
    	
    	// get the full set of IPs for this hostname
    	try {
    		InetAddress[] addrs = InetAddress.getAllByName(domainName);	
    		
    		System.out.printf("Resolved Addresses, Hostnames, Fully Qualified Domain names of %s:\n", domainName);
    		
    		for (InetAddress addr : addrs) {
    			System.out.printf("%s\t%s\t%s\n", addr.getHostAddress(), addr.getHostName(), addr.getCanonicalHostName());
    		}
    	} catch (UnknownHostException e) {
    		e.printStackTrace();
    		System.out.printf("Could not resolve %s\n", domainName);
    	}
        
        
    }

    private static void getDNSnameForIP() {
    	// prompt & retrieve IP address
    	System.out.println("Enter the IP address you would like to resolve: ");
    	String ipInput = scanner.nextLine();
    	
		try {
			InetAddress ip = InetAddress.getByName(ipInput);
			
	    	String hostname = ip.getHostName();
			System.out.printf("Resolved hostname for %s: %s", ipInput, hostname);
		} catch (UnknownHostException e) {
			e.printStackTrace();
			System.out.printf("Could not resolve hostname for %s\n", ipInput);
		}
    }

    private static void displayLocalHostInfo() {
    	// print your local hosts IP address, hostname & fully qualifies domain name
        try {
			InetAddress localhost = InetAddress.getLocalHost();
			
			System.out.printf("Localhost Information:\n\tIP: %s\n\tHostname: %s\n\tFully Qualified Name: %s\n",
				localhost.getHostAddress(), localhost.getHostName(), localhost.getCanonicalHostName()
			);
		} catch (UnknownHostException e) {
			e.printStackTrace();
			System.out.println("Could not get localhost information.");
		}
        
    }

    private static void checkReachability() {
    	// prompt & retrieve either a hostname or IP address
    	// determine if this is reachable within 3 seconds-print result either way1
    	System.out.println("Enter an IP address or hostname: ");
    	String input = scanner.nextLine();
    	
    	try {
    		InetAddress addr;
			addr = InetAddress.getByName(input); // accepts IP or domain name

			if (addr.isReachable(3000)) {
				System.out.println("Host is reachable within 3 seconds.");
			} else {
				System.out.println("Host is not reachable within 3 seconds.");
			}
    	} catch (UnknownHostException e) {
    		e.printStackTrace();
			System.out.println("Could not get host information.");
    	} catch (IOException e) {
    		e.printStackTrace();
			System.out.println("Could not get host information.");
    	}
    }
}
