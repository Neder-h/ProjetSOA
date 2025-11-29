using System;
using System.Runtime.Serialization;

namespace BillingService.Models
{
    [DataContract]
    public class Payment
    {
        [DataMember]
        public int Id { get; set; }

        [DataMember]
        public int InvoiceId { get; set; }

        [DataMember]
        public decimal Amount { get; set; }

        [DataMember]
        public DateTime PaidAt { get; set; } = DateTime.UtcNow;

        [DataMember]
        public string Method { get; set; } = string.Empty;

        public override string ToString()
        {
            return $"Payment {{ Id = {Id}, InvoiceId = {InvoiceId}, Amount = {Amount}, PaidAt = {PaidAt:o}, Method = {Method} }}";
        }
    }
}