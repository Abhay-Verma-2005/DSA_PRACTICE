# Write your MySQL query statement below
Select k.customer_id as "customer_id" , 
count(k.visit_id) as "count_no_trans" from Visits k left join transactions t on k.visit_id = t.visit_id where t.visit_id IS NULL
group by k.customer_id ;;