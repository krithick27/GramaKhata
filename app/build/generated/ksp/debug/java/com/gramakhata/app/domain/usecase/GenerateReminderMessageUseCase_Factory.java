package com.gramakhata.app.domain.usecase;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class GenerateReminderMessageUseCase_Factory implements Factory<GenerateReminderMessageUseCase> {
  @Override
  public GenerateReminderMessageUseCase get() {
    return newInstance();
  }

  public static GenerateReminderMessageUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static GenerateReminderMessageUseCase newInstance() {
    return new GenerateReminderMessageUseCase();
  }

  private static final class InstanceHolder {
    private static final GenerateReminderMessageUseCase_Factory INSTANCE = new GenerateReminderMessageUseCase_Factory();
  }
}
