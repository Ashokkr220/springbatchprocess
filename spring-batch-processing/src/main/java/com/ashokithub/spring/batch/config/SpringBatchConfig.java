package com.ashokithub.spring.batch.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.item.data.RepositoryItemReader;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

import com.ashokithub.spring.batch.entity.Customer;
import com.ashokithub.spring.batch.repository.CustomerRepository;

import lombok.AllArgsConstructor;

@Configuration
@EnableBatchProcessing
@AllArgsConstructor

public class SpringBatchConfig {

	private JobBuilderFactory builderFactory;
	private StepBuilderFactory stepBuilderFactory;
	private CustomerRepository customerRepository;
	
	
	public FlatFileItemReader<Customer> reader(){
		FlatFileItemReader<Customer> itemReader = new FlatFileItemReader<Customer>();
		itemReader.setResource(new FileSystemResource("/src/main/resources/customers-100.csv"));
		itemReader.setName("csvReader");
		itemReader.setLinesToSkip(1);
		itemReader.setLineMapper(lineMapper());
		return itemReader;
		
	}


	private LineMapper<Customer> lineMapper() {
		// TODO Auto-generated method stub
		DefaultLineMapper<Customer> lineMapper = new DefaultLineMapper<Customer>();
		DelimitedLineTokenizer lineTokenizer = new DelimitedLineTokenizer();
		lineTokenizer.setDelimiter(",");
		lineTokenizer.setStrict(false);
		lineTokenizer.setNames("Index","Customer Id","First Name","Last Name","Company","City","Country","Phone1","Phone2","Email","Subscription Date","Website");
		
		BeanWrapperFieldSetMapper<Customer>  fieldSetMapper = new BeanWrapperFieldSetMapper<>();
		fieldSetMapper.setTargetType(Customer.class);
		
		lineMapper.setLineTokenizer(lineTokenizer);
		lineMapper.setFieldSetMapper(fieldSetMapper);
		
		return lineMapper;
	}
	
	@Bean
	public CustomerProcessor processer() {
		return new CustomerProcessor();		
	}
	
	@Bean
	public RepositoryItemWriter<Customer> write(){
		RepositoryItemWriter<Customer> writer = new RepositoryItemWriter<>();
		writer.setRepository(customerRepository);
		writer.setMethodName("save");
		return writer;		
	}
	
	@Bean
	public Step step1() {
		
		return (Step) stepBuilderFactory.get("csv.step").<Customer,Customer>chunk(10)
				.reader(reader())
				.processor(processer())
				.writer(write())
				.build();
		
	}
	@Bean
	public Job runJob() {
				return (Job) builderFactory.get("Import Customers")
						.flow(step1())
						.end().build();
		
	}
	
	
}
