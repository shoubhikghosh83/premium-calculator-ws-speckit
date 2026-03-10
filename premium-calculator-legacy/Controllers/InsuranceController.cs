using System;
using System.Collections.Generic;
using System.Linq;
using System.Web.Mvc;
using LegacyInsuranceApp.Models;

namespace LegacyInsuranceApp.Controllers
{
    public class InsuranceController : Controller
    {
        private static List<InsuranceApplication> _applications = new List<InsuranceApplication>();
        private static int _idCounter = 1;

        public ActionResult Index()
        {
            ViewBag.InsuranceTypes = new List<string>
            {
                "Auto Insurance",
                "Medical Insurance",
                "House Insurance"
            };

            return View(_applications);
        }

        [HttpPost]
        public ActionResult Submit(string customerName, string customerAddress, string insuranceType)
        {
            if (string.IsNullOrEmpty(customerName) ||
                string.IsNullOrEmpty(customerAddress) ||
                string.IsNullOrEmpty(insuranceType))
            {
                ModelState.AddModelError("", "All fields are required.");
                return RedirectToAction("Index");
            }

            decimal premium = 0;

            if (insuranceType == "Auto Insurance")
            {
                premium = 5000;
            }
            else if (insuranceType == "Medical Insurance")
            {
                premium = 7000;
            }
            else if (insuranceType == "House Insurance")
            {
                premium = 10000;
            }
            else
            {
                ModelState.AddModelError("", "Invalid insurance type.");
                return RedirectToAction("Index");
            }

            if (customerName.Length > 10)
            {
                premium = premium - (premium * 0.05m);
            }

            if (customerAddress.Contains("Metro"))
            {
                premium = premium + (premium * 0.10m);
            }

            var application = new InsuranceApplication
            {
                Id = _idCounter++,
                CustomerName = customerName,
                CustomerAddress = customerAddress,
                InsuranceType = insuranceType,
                Premium = premium,
                CreatedDate = DateTime.Now
            };

            _applications.Add(application);

            return RedirectToAction("Index");
        }
    }
}
