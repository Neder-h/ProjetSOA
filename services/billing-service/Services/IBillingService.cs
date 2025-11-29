using System;
using System.Collections.Generic;
using System.ServiceModel;
using BillingService.Models;

namespace BillingService.Services
{
    [ServiceContract]
    public interface IBillingService
    {
        [OperationContract]
        Invoice CreateInvoice(string studentId, decimal amount, DateTime dueDate);

        [OperationContract]
        List<Invoice> GetInvoicesByStudent(string studentId);

        [OperationContract]
        Invoice? GetInvoiceById(int invoiceId);

        [OperationContract]
        Payment PayInvoice(int invoiceId, decimal amount, string method);

        [OperationContract]
        string GetInvoiceStatus(int invoiceId);
    }
}