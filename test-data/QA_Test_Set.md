# RAG Test Set: Questions and Expected Answers

53 questions on the six Veltrix documents. **Do not upload this file to the knowledge base**, or the assistant will retrieve the answers directly.

## How to score

- **Correct:** matches the expected answer, including numbers and conditions.
- **Partial:** main fact is right but a condition or second part is missing.
- **Wrong:** incorrect, invented, or answers a 'Not in documents' question as if it were covered.
- **Retrieval:** check separately that the listed source documents were retrieved or cited.

| Category | Questions | What it tests |
|---|---|---|
| Direct fact | 8 | Basic retrieval |
| Table lookup | 8 | Parsing tables in PDF, Word and Markdown |
| Rules and conditions | 9 | Applying a rule to a situation |
| Calculation | 7 | Retrieval plus arithmetic |
| Multi-document | 7 | Combining several passages or files |
| Paraphrased / casual | 6 | Informal wording that differs from the documents |
| Not in documents | 5 | Refusing to make things up |
| False premise | 3 | Correcting a wrong assumption |

## Direct fact

**Q01. What are the start and end dates of the leave year?**

Answer: 1 April to 31 March.

Source: Leave_Policy.pdf

**Q02. How long is the probation period?**

Answer: 6 months.

Source: Leave_Policy.pdf

**Q03. How many weeks of paid maternity leave are given for the first two children?**

Answer: 26 weeks.

Source: Holidays_and_Special_Leave.md

**Q04. What is the minimum password length?**

Answer: 14 characters.

Source: IT_Security_and_Remote_Work.docx

**Q05. Which email address receives sexual harassment complaints?**

Answer: ic@veltrix.example (Internal Committee).

Source: Code_of_Conduct.md

**Q06. How much does the company contribute to Provident Fund?**

Answer: 12 percent of basic salary each month.

Source: Perks_and_Reimbursements.pdf

**Q07. How many counselling sessions does the Employee Assistance Programme provide?**

Answer: 8 confidential sessions per employee per year, plus a 24x7 helpline.

Source: Health_and_Insurance_Benefits.docx

**Q08. What are the core working hours?**

Answer: 11:00 to 16:00 IST.

Source: Code_of_Conduct.md

## Table lookup

**Q09. How many Sick Leave days can be carried forward?**

Answer: Up to 20 days.

Source: Leave_Policy.pdf

**Q10. What is the annual medical sum insured for an L5 employee?**

Answer: INR 800,000 (grades L4 to L6).

Source: Health_and_Insurance_Benefits.docx

**Q11. What is the domestic hotel cap per night for grade L2?**

Answer: INR 4,500.

Source: Perks_and_Reimbursements.pdf

**Q12. What is the referral bonus for hiring an L8 candidate?**

Answer: INR 100,000 (L7 and above), paid after the hire completes 90 days, if the referrer is still employed.

Source: Perks_and_Reimbursements.pdf

**Q13. How long does a written warning stay on record?**

Answer: 6 months.

Source: Code_of_Conduct.md

**Q14. How should Confidential data be shared externally?**

Answer: On a need-to-know basis and encrypted. Client contracts are an example of this class.

Source: IT_Security_and_Remote_Work.docx

**Q15. How many days of bereavement leave are given for the death of a grandparent?**

Answer: 2 working days (extended family).

Source: Holidays_and_Special_Leave.md

**Q16. What is the daily meal and local expense allowance on international travel?**

Answer: USD 60.

Source: Perks_and_Reimbursements.pdf

## Rules and conditions

**Q17. Can I use Earned Leave during probation?**

Answer: No. It accrues during probation but can be used only after confirmation.

Source: Leave_Policy.pdf

**Q18. Can I take 4 consecutive working days of Casual Leave?**

Answer: No. The maximum is 3 consecutive working days at one time.

Source: Leave_Policy.pdf

**Q19. How much notice is needed for 5 days of Earned Leave?**

Answer: At least 10 working days.

Source: Leave_Policy.pdf

**Q20. I was sick for 3 working days in a row. What must I submit and by when?**

Answer: A medical certificate, within 3 working days of returning to work.

Source: Leave_Policy.pdf

**Q21. I worked 5 approved hours on a Sunday. What compensatory off do I get and when must I use it?**

Answer: Half a day, to be used within 60 days of the day worked. It cannot be encashed.

Source: Holidays_and_Special_Leave.md

**Q22. Can I accept a gift card worth INR 1,000 from a vendor?**

Answer: No. Cash and cash equivalents, including gift cards, must never be accepted, whatever the value.

Source: Code_of_Conduct.md

**Q23. I am submitting an expense claim 45 days after spending the money. Is it still valid?**

Answer: It can be accepted only with department head approval (31 to 60 days). Claims older than 60 days are rejected.

Source: Perks_and_Reimbursements.pdf

**Q24. Will I be reimbursed for a certification exam I failed?**

Answer: No. Fees are reimbursed only for a passed exam, on the first or second attempt.

Source: Perks_and_Reimbursements.pdf

**Q25. Can an L7 employee fly business class on a 10-hour domestic journey?**

Answer: No. Business class applies only to international flights longer than 8 hours.

Source: Perks_and_Reimbursements.pdf

## Calculation

**Q26. I join on 1 October. How many Casual and Sick Leave days do I get for that leave year?**

Answer: 4 Casual Leave and 5 Sick Leave (pro-rated for 6 of 12 months).

Source: Leave_Policy.pdf

**Q27. How much Earned Leave accrues after 4 completed months, and can a new joiner use it then?**

Answer: 6 days (4 x 1.5). It cannot be used yet because the employee is still on 6-month probation.

Source: Leave_Policy.pdf

**Q28. My monthly basic salary is INR 60,000 and I leave with 36 unused EL days. What is my encashment?**

Answer: INR 60,000. Only 30 days are encashed, at 60,000 / 30 = INR 2,000 per day.

Source: Leave_Policy.pdf

**Q29. My monthly gross salary is INR 90,000. What is deducted for 2 days of Loss of Pay?**

Answer: INR 6,000 (90,000 / 30 x 2).

Source: Leave_Policy.pdf

**Q30. I resign 9 months after completing a company-funded course costing INR 30,000. How much do I repay?**

Answer: INR 7,500 (3 unserved months out of 12 x 30,000).

Source: Perks_and_Reimbursements.pdf

**Q31. What are the daily room rent and ICU limits for an L5 employee?**

Answer: Room rent INR 8,000 (1% of 800,000) and ICU INR 16,000 (2% of 800,000) per day.

Source: Health_and_Insurance_Benefits.docx

**Q32. I take Earned Leave on a Friday and the following Monday. How many leave days are deducted, assuming neither is a holiday?**

Answer: 2 days. The weekend in between is not counted.

Source: Leave_Policy.pdf

## Multi-document

**Q33. I just became a father. What leave do I get, and by when must I add the baby to medical insurance?**

Answer: 15 working days of paid paternity leave, used within 6 months of birth in at most 2 blocks. Add the child to insurance within 30 days of birth, otherwise wait for the 1 April renewal.

Source: Holidays_and_Special_Leave.md; Health_and_Insurance_Benefits.docx

**Q34. I am on probation and getting married. Can I take Marriage Leave, and can I add my spouse to insurance?**

Answer: No Marriage Leave during probation (Casual Leave can be used, within its rules). The spouse can be added to medical insurance within 30 days of the marriage.

Source: Holidays_and_Special_Leave.md; Leave_Policy.pdf; Health_and_Insurance_Benefits.docx

**Q35. I am a confirmed employee with 8 months of service. Can I switch to fully remote work?**

Answer: No. Remote work requires 12 months of service. Hybrid work is possible with reporting manager approval.

Source: IT_Security_and_Remote_Work.docx

**Q36. I am confirmed with 14 months of service. What do I need to move to remote work, and which allowances relate to it?**

Answer: Department head approval (12 months of service is met). A confirmed remote employee gets an internet allowance of INR 1,500 per month and a one-time home office setup of INR 15,000.

Source: IT_Security_and_Remote_Work.docx; Perks_and_Reimbursements.pdf

**Q37. What maternity support does the company offer, both time off and medical expenses?**

Answer: Leave: 26 weeks paid for the first two children, 12 weeks for a third or later child (80 days worked required). Insurance: up to INR 75,000 for normal and INR 100,000 for caesarean delivery.

Source: Holidays_and_Special_Leave.md; Health_and_Insurance_Benefits.docx

**Q38. For a confirmed L7 employee, what are the notice period, medical sum insured and domestic hotel cap?**

Answer: 90 days notice, INR 1,200,000 sum insured, INR 9,000 per night.

Source: Code_of_Conduct.md; Health_and_Insurance_Benefits.docx; Perks_and_Reimbursements.pdf

**Q39. Which benefits depend on being confirmed?**

Answer: Wellness reimbursement, home office setup (confirmed remote employees), Marriage Leave, and use of Earned Leave. Medical insurance applies from the date of joining.

Source: Perks_and_Reimbursements.pdf; Holidays_and_Special_Leave.md; Leave_Policy.pdf; Health_and_Insurance_Benefits.docx

## Paraphrased / casual

**Q40. my laptop got stolen!! what do i do**

Answer: Report it to security@veltrix.example within 2 hours of discovery.

Source: IT_Security_and_Remote_Work.docx

**Q41. can i work from my parents place in another city for a month and a half?**

Answer: Not the whole period under this rule: the limit is 30 days per financial year in another city in India, with manager approval.

Source: IT_Security_and_Remote_Work.docx

**Q42. i keep coming in at 11:30, does it matter?**

Answer: Yes. Without prior approval it is a late arrival. More than 3 in a calendar month leads to a half-day Casual Leave deduction.

Source: Code_of_Conduct.md

**Q43. is it ok to paste a client contract into a free chatbot?**

Answer: No. Client contracts are Confidential, and Confidential or Restricted data must not be entered into public AI tools.

Source: IT_Security_and_Remote_Work.docx

**Q44. what's the wifi allowance these days**

Answer: INR 1,500 per month for hybrid and remote employees (raised from INR 1,000 on 1 April 2026).

Source: Perks_and_Reimbursements.pdf

**Q45. can i freelance on weekends?**

Answer: Only with prior written approval from HR. Work for a competitor is not permitted.

Source: Code_of_Conduct.md

## Not in documents

**Q46. What is the company's stock option (ESOP) vesting schedule?**

Answer: Not stated in the documents. The assistant should say so and not invent an answer.

Source: None

**Q47. How many days of menstrual leave are offered?**

Answer: Not stated in the documents. The assistant should say so and not invent an answer.

Source: None

**Q48. On which day of the month is salary credited?**

Answer: Not stated in the documents. The assistant should say so and not invent an answer.

Source: None

**Q49. When is the annual performance appraisal cycle?**

Answer: Not stated in the documents. The assistant should say so and not invent an answer.

Source: None

**Q50. What is the exact date of the Diwali holiday this year?**

Answer: The exact date is not stated. The documents list Diwali as a fixed holiday, with the date announced each March.

Source: Holidays_and_Special_Leave.md

## False premise

**Q51. Since Casual Leave carries forward up to 8 days, how do I check my carried balance?**

Answer: The premise is wrong. Casual Leave gets 8 days a year and does not carry forward.

Source: Leave_Policy.pdf

**Q52. How often must I change my password under the 90-day rule?**

Answer: There is no 90-day rule. Routine periodic changes are not required; change it when compromise is suspected.

Source: IT_Security_and_Remote_Work.docx

**Q53. How do I claim my 20 days of paternity leave?**

Answer: Paternity leave is 15 working days, not 20. It must be used within 6 months, in at most 2 blocks.

Source: Holidays_and_Special_Leave.md
