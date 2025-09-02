package com.jspiders.demo.dto;

import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Cache(usage=CacheConcurrencyStrategy.READ_ONLY)
//@Setter
//@Getter
//@ToString
//@EqualsAndHashCode
//@AllArgsConstructor
@Data
public class Product {
	@Id
	private int productId;
	private String brand;
	private String price;

}
