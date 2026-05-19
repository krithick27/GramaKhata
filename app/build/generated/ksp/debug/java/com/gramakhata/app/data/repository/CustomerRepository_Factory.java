package com.gramakhata.app.data.repository;

import com.gramakhata.app.data.local.dao.CustomerDao;
import com.gramakhata.app.data.local.dao.TransactionDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class CustomerRepository_Factory implements Factory<CustomerRepository> {
  private final Provider<CustomerDao> customerDaoProvider;

  private final Provider<TransactionDao> transactionDaoProvider;

  public CustomerRepository_Factory(Provider<CustomerDao> customerDaoProvider,
      Provider<TransactionDao> transactionDaoProvider) {
    this.customerDaoProvider = customerDaoProvider;
    this.transactionDaoProvider = transactionDaoProvider;
  }

  @Override
  public CustomerRepository get() {
    return newInstance(customerDaoProvider.get(), transactionDaoProvider.get());
  }

  public static CustomerRepository_Factory create(Provider<CustomerDao> customerDaoProvider,
      Provider<TransactionDao> transactionDaoProvider) {
    return new CustomerRepository_Factory(customerDaoProvider, transactionDaoProvider);
  }

  public static CustomerRepository newInstance(CustomerDao customerDao,
      TransactionDao transactionDao) {
    return new CustomerRepository(customerDao, transactionDao);
  }
}
