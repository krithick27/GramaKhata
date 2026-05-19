package com.gramakhata.app.viewmodel;

import com.gramakhata.app.data.repository.CustomerRepository;
import com.gramakhata.app.data.repository.ReportRepository;
import com.gramakhata.app.data.repository.TransactionRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class DashboardViewModel_Factory implements Factory<DashboardViewModel> {
  private final Provider<TransactionRepository> transactionRepositoryProvider;

  private final Provider<CustomerRepository> customerRepositoryProvider;

  private final Provider<ReportRepository> reportRepositoryProvider;

  public DashboardViewModel_Factory(Provider<TransactionRepository> transactionRepositoryProvider,
      Provider<CustomerRepository> customerRepositoryProvider,
      Provider<ReportRepository> reportRepositoryProvider) {
    this.transactionRepositoryProvider = transactionRepositoryProvider;
    this.customerRepositoryProvider = customerRepositoryProvider;
    this.reportRepositoryProvider = reportRepositoryProvider;
  }

  @Override
  public DashboardViewModel get() {
    return newInstance(transactionRepositoryProvider.get(), customerRepositoryProvider.get(), reportRepositoryProvider.get());
  }

  public static DashboardViewModel_Factory create(
      Provider<TransactionRepository> transactionRepositoryProvider,
      Provider<CustomerRepository> customerRepositoryProvider,
      Provider<ReportRepository> reportRepositoryProvider) {
    return new DashboardViewModel_Factory(transactionRepositoryProvider, customerRepositoryProvider, reportRepositoryProvider);
  }

  public static DashboardViewModel newInstance(TransactionRepository transactionRepository,
      CustomerRepository customerRepository, ReportRepository reportRepository) {
    return new DashboardViewModel(transactionRepository, customerRepository, reportRepository);
  }
}
