package com.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.config.Configuration;
import com.entity.Transaction;

public class Main {
     public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(Configuration.class);
	    Transaction tr = context.getBean(Transaction.class);
	    tr.Trans();
 
     }
}
