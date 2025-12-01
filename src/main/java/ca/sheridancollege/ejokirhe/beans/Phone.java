package ca.sheridancollege.ejokirhe.beans;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Phone {
	int id;
	String phone;
	String model;
	double price;
	String category;
	String features;
}
