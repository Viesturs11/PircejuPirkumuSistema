import java.io.BufferedReader;
import java.util.*;
import java.io.IOException;
import java.io.InputStreamReader;

public class Kursa_darbs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Komandas apraksts: ");
		System.out.println("1 - Ievadit pirceju un pirkumu summu");
		System.out.println("2 - Izvadit ievadito infomaciju");
		System.out.println("3 - Beigt programmu");
		System.out.println(" ");
		Input_data user = new Input_data();
		Report_data report = new Report_data();
		do {
			System.out.println(" Ievadi komandu: ");
			BufferedReader pirc = new BufferedReader(new InputStreamReader(System.in));
			String input = "";
			try {
				input = pirc.readLine();
			} catch (IOException e) {
				e.printStackTrace();
			}
			switch (input) {
			case "1":
				user.add();
				break;
			case "2":
				report.report(user.get_data());
				break;
			case "3":
				System.out.println("Paldies par darbu");
				System.exit(0);
				break;
			default:
				System.out.println("komanda nav saprasta");
				break;
			}
		} while (true);
	}
}

class Input_data {
	ArrayList data = new ArrayList();

	public ArrayList get_data() {
		return this.data;
	}

	public void add() {
		BufferedReader pirc = new BufferedReader(new InputStreamReader(System.in));

		int count = this.data.size() + 1;

		if (count == 0) {
			count = 1;
		}

		System.out.print("Ievadiet pirceja (" + count + ") pirkumu summu: ");
		try {
			String input = pirc.readLine();
			int user_input = Integer.parseInt(input);
			this.data.add(input);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}

class Report_data {
	public void report(ArrayList data) {
		int count = data.size();
		System.out.println("Pirceju skaits " + count);
		int sum = 0;
		for (int i = 0; i < data.size(); i++) {
			String value = data.get(i).toString();
			int val = Integer.parseInt(value);
			sum += val;
		}
		System.out.println("Kopeja pirceja summa ir: " + sum);
	}
}
