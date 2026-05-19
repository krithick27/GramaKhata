package com.gramakhata.app.data.repository;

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
public final class ReportRepository_Factory implements Factory<ReportRepository> {
  private final Provider<TransactionRepository> transactionRepositoryProvider;

  private final Provider<CustomerRepository> customerRepositoryProvider;

  public ReportRepository_Factory(Provider<TransactionRepository> transactionRepositoryProvider,
      Provider<CustomerRepository> customerRepositoryProvider) {
    this.transactionRepositoryProvider = transactionRepositoryProvider;
    this.customerRepositoryProvider = customerRepositoryProvider;
  }

  @Override
  public ReportRepository get() {
    return newInstance(transactionRepositoryProvider.get(), customerRepositoryProvider.get());
  }

  public static ReportRepository_Factory create(
      Provider<TransactionRepository> transactionRepositoryProvider,
      Provider<CustomerRepository> customerRepositoryProvider) {
    return new ReportRepository_Factory(transactionRepositoryProvider, customerRepositoryProvider);
  }

  public static ReportRepository newInstance(TransactionRepository transactionRepository,
      CustomerRepository customerRepository) {
    return new ReportRepository(transactionRepository, customerRepository);
  }
}
