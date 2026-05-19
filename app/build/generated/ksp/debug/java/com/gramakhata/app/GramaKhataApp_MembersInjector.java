package com.gramakhata.app;

import com.gramakhata.app.data.local.dao.CustomerDao;
import com.gramakhata.app.data.local.dao.TransactionDao;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class GramaKhataApp_MembersInjector implements MembersInjector<GramaKhataApp> {
  private final Provider<CustomerDao> customerDaoProvider;

  private final Provider<TransactionDao> transactionDaoProvider;

  public GramaKhataApp_MembersInjector(Provider<CustomerDao> customerDaoProvider,
      Provider<TransactionDao> transactionDaoProvider) {
    this.customerDaoProvider = customerDaoProvider;
    this.transactionDaoProvider = transactionDaoProvider;
  }

  public static MembersInjector<GramaKhataApp> create(Provider<CustomerDao> customerDaoProvider,
      Provider<TransactionDao> transactionDaoProvider) {
    return new GramaKhataApp_MembersInjector(customerDaoProvider, transactionDaoProvider);
  }

  @Override
  public void injectMembers(GramaKhataApp instance) {
    injectCustomerDao(instance, customerDaoProvider.get());
    injectTransactionDao(instance, transactionDaoProvider.get());
  }

  @InjectedFieldSignature("com.gramakhata.app.GramaKhataApp.customerDao")
  public static void injectCustomerDao(GramaKhataApp instance, CustomerDao customerDao) {
    instance.customerDao = customerDao;
  }

  @InjectedFieldSignature("com.gramakhata.app.GramaKhataApp.transactionDao")
  public static void injectTransactionDao(GramaKhataApp instance, TransactionDao transactionDao) {
    instance.transactionDao = transactionDao;
  }
}
