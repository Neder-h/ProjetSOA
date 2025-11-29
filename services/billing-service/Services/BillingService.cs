using System;
using System.Collections.Generic;
using System.Linq;
using System.ServiceModel;
using BillingService.Models;

namespace BillingService.Services
{
    public class BillingService : IBillingService
    {
        private readonly List<Invoice> invoices;
        private readonly List<Payment> payments;
        private int invoiceIdCounter;
        private int paymentIdCounter;

        public BillingService()
        {
            invoices = new List<Invoice>();
            payments = new List<Payment>();
            invoiceIdCounter = 0;
            paymentIdCounter = 0;

            invoices.Add(new Invoice
            {
                Id = ++invoiceIdCounter,
                StudentId = "stu-demo-1",
                Amount = 500m,
                DueDate = DateTime.UtcNow.AddDays(30),
                Status = "PENDING",
                CreatedAt = DateTime.UtcNow
            });

            invoices.Add(new Invoice
            {
                Id = ++invoiceIdCounter,
                StudentId = "stu-demo-2",
                Amount = 750m,
                DueDate = DateTime.UtcNow.AddDays(15),
                Status = "PENDING",
                CreatedAt = DateTime.UtcNow
            });
        }

        public Invoice CreateInvoice(string studentId, decimal amount, DateTime dueDate)
        {
            Console.WriteLine($"CreateInvoice: studentId={studentId}, amount={amount}");
            var invoice = new Invoice
            {
                Id = ++invoiceIdCounter,
                StudentId = studentId,
                Amount = amount,
                DueDate = dueDate,
                Status = "PENDING",
                CreatedAt = DateTime.UtcNow
            };

            invoices.Add(invoice);
            return invoice;
        }

        public List<Invoice> GetInvoicesByStudent(string studentId)
        {
            Console.WriteLine($"GetInvoicesByStudent: studentId={studentId}");
            return invoices.Where(i => i.StudentId == studentId).ToList();
        }

        public Invoice? GetInvoiceById(int invoiceId)
        {
            Console.WriteLine($"GetInvoiceById: invoiceId={invoiceId}");
            return invoices.FirstOrDefault(i => i.Id == invoiceId);
        }

        public Payment PayInvoice(int invoiceId, decimal amount, string method)
        {
            Console.WriteLine($"PayInvoice: invoiceId={invoiceId}, amount={amount}, method={method}");
            var invoice = GetInvoiceById(invoiceId);
            if (invoice == null)
            {
                throw new FaultException($"Invoice {invoiceId} not found");
            }

            var payment = new Payment
            {
                Id = ++paymentIdCounter,
                InvoiceId = invoiceId,
                Amount = amount,
                Method = method,
                PaidAt = DateTime.UtcNow
            };

            payments.Add(payment);

            if (amount >= invoice.Amount)
            {
                invoice.Status = "PAID";
            }
            else
            {
                invoice.Status = "PARTIALLY_PAID";
            }

            return payment;
        }

        public string GetInvoiceStatus(int invoiceId)
        {
            Console.WriteLine($"GetInvoiceStatus: invoiceId={invoiceId}");
            var invoice = GetInvoiceById(invoiceId);
            return invoice?.Status ?? "NOT_FOUND";
        }
    }
}