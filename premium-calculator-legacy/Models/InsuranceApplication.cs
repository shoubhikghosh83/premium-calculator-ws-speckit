using System;

namespace LegacyInsuranceApp.Models
{
    public class InsuranceApplication
    {
        public int Id { get; set; }
        public string CustomerName { get; set; }
        public string CustomerAddress { get; set; }
        public string InsuranceType { get; set; }
        public decimal Premium { get; set; }
        public DateTime CreatedDate { get; set; }
    }
}
