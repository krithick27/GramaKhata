package com.gramakhata.app.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import com.gramakhata.app.data.repository.CustomerRepository;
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
public final class AddEditCustomerViewModel_Factory implements Factory<AddEditCustomerViewModel> {
  private final Provider<CustomerRepository> customerRepositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public AddEditCustomerViewModel_Factory(Provider<CustomerRepository> customerRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.customerRepositoryProvider = customerRepositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public AddEditCustomerViewModel get() {
    return newInstance(customerRepositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static AddEditCustomerViewModel_Factory create(
      Provider<CustomerRepository> customerRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new AddEditCustomerViewModel_Factory(customerRepositoryProvider, savedStateHandleProvider);
  }

  public static AddEditCustomerViewModel newInstance(CustomerRepository customerRepository,
      SavedStateHandle savedStateHandle) {
    return new AddEditCustomerViewModel(customerRepository, savedStateHandle);
  }
}
