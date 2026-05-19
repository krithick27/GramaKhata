package com.gramakhata.app.viewmodel;

import android.content.Context;
import androidx.lifecycle.SavedStateHandle;
import com.gramakhata.app.data.repository.CustomerRepository;
import com.gramakhata.app.data.repository.TransactionRepository;
import com.gramakhata.app.data.settings.SettingsDataStore;
import com.gramakhata.app.domain.usecase.GenerateReminderMessageUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class CustomerDetailViewModel_Factory implements Factory<CustomerDetailViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<CustomerRepository> customerRepositoryProvider;

  private final Provider<TransactionRepository> transactionRepositoryProvider;

  private final Provider<SettingsDataStore> settingsDataStoreProvider;

  private final Provider<GenerateReminderMessageUseCase> reminderMessageUseCaseProvider;

  private final Provider<Context> contextProvider;

  public CustomerDetailViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<CustomerRepository> customerRepositoryProvider,
      Provider<TransactionRepository> transactionRepositoryProvider,
      Provider<SettingsDataStore> settingsDataStoreProvider,
      Provider<GenerateReminderMessageUseCase> reminderMessageUseCaseProvider,
      Provider<Context> contextProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.customerRepositoryProvider = customerRepositoryProvider;
    this.transactionRepositoryProvider = transactionRepositoryProvider;
    this.settingsDataStoreProvider = settingsDataStoreProvider;
    this.reminderMessageUseCaseProvider = reminderMessageUseCaseProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public CustomerDetailViewModel get() {
    return newInstance(savedStateHandleProvider.get(), customerRepositoryProvider.get(), transactionRepositoryProvider.get(), settingsDataStoreProvider.get(), reminderMessageUseCaseProvider.get(), contextProvider.get());
  }

  public static CustomerDetailViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<CustomerRepository> customerRepositoryProvider,
      Provider<TransactionRepository> transactionRepositoryProvider,
      Provider<SettingsDataStore> settingsDataStoreProvider,
      Provider<GenerateReminderMessageUseCase> reminderMessageUseCaseProvider,
      Provider<Context> contextProvider) {
    return new CustomerDetailViewModel_Factory(savedStateHandleProvider, customerRepositoryProvider, transactionRepositoryProvider, settingsDataStoreProvider, reminderMessageUseCaseProvider, contextProvider);
  }

  public static CustomerDetailViewModel newInstance(SavedStateHandle savedStateHandle,
      CustomerRepository customerRepository, TransactionRepository transactionRepository,
      SettingsDataStore settingsDataStore, GenerateReminderMessageUseCase reminderMessageUseCase,
      Context context) {
    return new CustomerDetailViewModel(savedStateHandle, customerRepository, transactionRepository, settingsDataStore, reminderMessageUseCase, context);
  }
}
