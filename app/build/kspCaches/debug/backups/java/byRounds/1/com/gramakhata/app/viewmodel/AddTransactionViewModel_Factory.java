package com.gramakhata.app.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import com.gramakhata.app.data.repository.CustomerRepository;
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
public final class AddTransactionViewModel_Factory implements Factory<AddTransactionViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<CustomerRepository> customerRepositoryProvider;

  private final Provider<TransactionRepository> transactionRepositoryProvider;

  public AddTransactionViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<CustomerRepository> customerRepositoryProvider,
      Provider<TransactionRepository> transactionRepositoryProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.customerRepositoryProvider = customerRepositoryProvider;
    this.transactionRepositoryProvider = transactionRepositoryProvider;
  }

  @Override
  public AddTransactionViewModel get() {
    return newInstance(savedStateHandleProvider.get(), customerRepositoryProvider.get(), transactionRepositoryProvider.get());
  }

  public static AddTransactionViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<CustomerRepository> customerRepositoryProvider,
      Provider<TransactionRepository> transactionRepositoryProvider) {
    return new AddTransactionViewModel_Factory(savedStateHandleProvider, customerRepositoryProvider, transactionRepositoryProvider);
  }

  public static AddTransactionViewModel newInstance(SavedStateHandle savedStateHandle,
      CustomerRepository customerRepository, TransactionRepository transactionRepository) {
    return new AddTransactionViewModel(savedStateHandle, customerRepository, transactionRepository);
  }
}
