package com.gramakhata.app.viewmodel;

import android.content.Context;
import com.gramakhata.app.data.repository.ReportRepository;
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
public final class ReportsViewModel_Factory implements Factory<ReportsViewModel> {
  private final Provider<ReportRepository> reportRepositoryProvider;

  private final Provider<Context> contextProvider;

  public ReportsViewModel_Factory(Provider<ReportRepository> reportRepositoryProvider,
      Provider<Context> contextProvider) {
    this.reportRepositoryProvider = reportRepositoryProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public ReportsViewModel get() {
    return newInstance(reportRepositoryProvider.get(), contextProvider.get());
  }

  public static ReportsViewModel_Factory create(Provider<ReportRepository> reportRepositoryProvider,
      Provider<Context> contextProvider) {
    return new ReportsViewModel_Factory(reportRepositoryProvider, contextProvider);
  }

  public static ReportsViewModel newInstance(ReportRepository reportRepository, Context context) {
    return new ReportsViewModel(reportRepository, context);
  }
}
