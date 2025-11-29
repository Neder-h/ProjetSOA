using System;
using System.Runtime.Serialization;

namespace BillingService.Models
{
    [DataContract]
    public class Invoice
    {
        [DataMember]
        public int Id { get; set; }

        [DataMember]
        public string StudentId { get; set; } = string.Empty;

        [DataMember]
        public decimal Amount { get; set; }

        [DataMember]
        public DateTime DueDate { get; set; }

        [DataMember]
        public string Status { get; set; } = "PENDING";

        [DataMember]
        public DateTime CreatedAt { get; set; } = DateTime.UtcNow;

        public override string ToString()
        {
            return $"Invoice {{ Id = {Id}, StudentId = {StudentId}, Amount = {Amount}, DueDate = {DueDate:o}, Status = {Status} }}";
        }
    }
}