package com.gramakhata.app.ui.navigation

object Routes {
    const val DASHBOARD = "dashboard"
    const val CUSTOMERS = "customers"
    const val ADD_CUSTOMER = "add_customer"
    const val EDIT_CUSTOMER = "edit_customer/{customerId}"
    const val CUSTOMER_DETAIL = "customer_detail/{customerId}"
    const val ADD_TRANSACTION = "add_transaction"
    const val ADD_TRANSACTION_FOR_CUSTOMER = "add_transaction/{customerId}"
    const val REPORTS = "reports"
    const val SETTINGS = "settings"

    fun editCustomer(customerId: Long) = "edit_customer/$customerId"
    fun customerDetail(customerId: Long) = "customer_detail/$customerId"
    fun addTransactionForCustomer(customerId: Long) = "add_transaction/$customerId"
}
