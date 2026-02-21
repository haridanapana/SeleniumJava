package streams;

import java.util.ArrayList;
import java.util.List;

class Product {

	int id;
	String productName;
	double price;

	public Product(int id, String pname, double price) {

		this.id = id;
		this.productName = pname;
		this.price = price;

	}
}

public class FilterDemo4 {

	public static void main(String[] args) {

		List<Product> productList = new ArrayList<Product>();
		productList.add(new Product(1, "Hp Laptop", 20000));
		productList.add(new Product(2, "Dell Laptop", 30000));
		productList.add(new Product(1, "Lenovo Laptop", 28000));
		productList.add(new Product(1, "Sony Laptop", 23000));
		productList.add(new Product(1, "Apple Laptop", 90000));

		productList.stream().filter(p -> p.price > 25000).forEach(p -> System.out.println(p.price));

	}

}
