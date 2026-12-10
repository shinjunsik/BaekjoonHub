-- 코드를 입력하세요
select p.PRODUCT_ID, p.PRODUCT_NAME, SUM(p.PRICE*o.AMOUNT) as TOTAL_SALES
from FOOD_PRODUCT p
join FOOD_ORDER o
    on o.PRODUCT_ID=p.PRODUCT_ID
where o.PRODUCE_DATE between '2022-05-01' and '2022-05-31'
group by p.PRODUCT_ID
order by TOTAL_SALES desc, p.PRODUCT_ID asc;