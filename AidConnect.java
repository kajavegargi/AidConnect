import java.util.*;

class Beneficiary
{
    String name;
    String location;
    int severity;
    int daysSinceLastAid;
    int dependents;
    int priorityScore;

    Beneficiary(String name, String location, int severity, int daysSinceLastAid, int dependents)
    {
        this.name = name;
        this.location = location;
        this.severity = severity;
        this.daysSinceLastAid = daysSinceLastAid;
        this.dependents = dependents;
        calculatePriority();
    }

    void calculatePriority()
    {
        // Higher severity & days since aid = higher priority
        priorityScore = (severity * 3) + (daysSinceLastAid * 2) + (dependents*1.5);
    }

    @Override
    public String toString()
    {
        return name + " | Location: " + location + " | Severity: " + severity +
               " | Days since aid: " + daysSinceLastAid +
               " | Dependents: " + dependents +
               " | Priority: " + priorityScore;
    }
}

class Donor
{
    String donorName;
    String donationType;
    int amount;

    Donor(String donorName, String donationType, int amount)
    {
        this.donorName = donorName;
        this.donationType = donationType;
        this.amount = amount;
    }

    @Override
    public String toString()
    {
        return donorName + " | Donated: " + donationType + " | Amount: " + amount;
    }
}

class AidHistory
{
    String beneficiaryName;
    String aidType;
    String date;

    AidHistory(String beneficiaryName, String aidType, String date)
    {
        this.beneficiaryName = beneficiaryName;
        this.aidType = aidType;
        this.date = date;
    }

    @Override
    public String toString()
    {
        return "Beneficiary: " + beneficiaryName + " | Aid Type: " + aidType + " | Date: " + date;
    }
}

public class AidConnect
{
    static PriorityQueue<Beneficiary> beneficiaryQueue =
        new PriorityQueue<>((a, b) -> Integer.compare(b.priorityScore, a.priorityScore)); //  Max-Heap

    static List<Donor> donorList = new ArrayList<>();
    static List<AidHistory> aidHistory = new ArrayList<>();
    static Map<String, Integer> inventory = new HashMap<>(); // stores total amount per resource type

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args)
    {
        int choice;
        do
        {
            System.out.println("\n--- AidConnect Menu ---");
            System.out.println("1. Add Beneficiary");
            System.out.println("2. Add Donor/Donation");
            System.out.println("3. Distribute Aid");
            System.out.println("4. Show Top Donors");
            System.out.println("5. Manage Inventory");
            System.out.println("6. View Aid History");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice)
            {
                case 1:
                    addBeneficiary();
                    break;
                case 2:
                    addDonor();
                    break;
                case 3:
                    distributeAid();
                    break;
                case 4:
                    showTopDonors();
                    break;
                case 5:
                    manageInventory();
                    break;
                case 6:
                    viewAidHistory();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 7);
    }

    static void addBeneficiary()
    {
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Location: ");
        String location = sc.nextLine();

        System.out.print("Severity (1–5, where 1 = lowest and 5 = most critical): ");
        int severity = sc.nextInt();

        System.out.print("Days since last aid: ");
        int days = sc.nextInt();

        System.out.print("Dependents: ");
        int dep = sc.nextInt();

        Beneficiary b = new Beneficiary(name, location, severity, days, dep);
        beneficiaryQueue.add(b);
        System.out.println("Beneficiary added successfully!");
    }

    static void addDonor()
    {
        System.out.print("Donor Name: ");
        String name = sc.nextLine();

        System.out.print("Donation Type (Food/Medicine/Clothes/etc): ");
        String type = sc.nextLine();

        System.out.print("Amount: ");
        int amount = sc.nextInt();

        donorList.add(new Donor(name, type, amount));

        //  Update inventory total
        inventory.put(type, inventory.getOrDefault(type, 0) + amount);

        System.out.println("Donation added successfully!");
    }

    static void distributeAid()
    {
        if (beneficiaryQueue.isEmpty())
        {
            System.out.println("No beneficiaries in queue!");
            return;
        }

        Beneficiary top = beneficiaryQueue.poll();
        System.out.println("\nDistributing aid to: " + top.name);
        System.out.print("Enter type of aid given: ");
        String aidType = sc.nextLine();

        //  Reduce from inventory if available
        if (inventory.containsKey(aidType) && inventory.get(aidType) > 0)
        {
            inventory.put(aidType, inventory.get(aidType) - 1);
            if (inventory.get(aidType) == 0)
            {
                inventory.remove(aidType);
            }
            String date = new Date().toString();
            aidHistory.add(new AidHistory(top.name, aidType, date));
            System.out.println("Aid distributed successfully to " + top.name + "!");
        }
        else
        {
            System.out.println("Aid type not available in inventory!");
        }
    }

    static void showTopDonors()
    {
        if (donorList.isEmpty())
        {
            System.out.println("No donors yet!");
            return;
        }

        System.out.println("\n--- Donor List ---");
        for (Donor d : donorList)
        {
            System.out.println(d);
        }
    }

    static void manageInventory()
    {
        if (inventory.isEmpty())
        {
            System.out.println("No resources available currently!");
            return;
        }

        System.out.println("\n--- Current Inventory ---");
        for (Map.Entry<String, Integer> entry : inventory.entrySet())
        {
            System.out.println(entry.getKey() + " : " + entry.getValue() + " units");
        }
    }

    static void viewAidHistory()
    {
        if (aidHistory.isEmpty())
        {
            System.out.println("No aid history yet!");
            return;
        }

        System.out.println("\n--- Aid History ---");
        for (AidHistory a : aidHistory)
        {
            System.out.println(a);
        }
    }
}

