package com.umain.pos.domain

import org.koin.dsl.module

/**
 * Hand-written Koin module for the demo's single binding. We skip Koin annotations +
 * compiler plugin here because the 1.0.0-RC compiler plugin's generated-source package
 * isn't stable on AGP 9 alpha + K2 2.3 yet — and we only have one binding to register.
 *
 * If/when the compiler plugin stabilizes, this can be replaced with
 * `@Module @ComponentScan class DomainModule` and `DomainModule().module`.
 */
val domainModule = module {
    single<PaymentProcessor> { MockPaymentProcessor() }
}
