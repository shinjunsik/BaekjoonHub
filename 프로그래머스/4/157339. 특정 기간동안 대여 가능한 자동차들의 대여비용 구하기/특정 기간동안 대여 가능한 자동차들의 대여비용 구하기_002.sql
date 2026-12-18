-- 코드를 입력하세요
SELECT 
    car.CAR_ID,
    car.CAR_TYPE,
    truncate(car.DAILY_FEE*(100-discount.DISCOUNT_RATE)*30*0.01,0) as FEE
from CAR_RENTAL_COMPANY_CAR car
inner join CAR_RENTAL_COMPANY_DISCOUNT_PLAN discount
    on car.CAR_TYPE=discount.CAR_TYPE
where car.CAR_TYPE in ('세단', 'SUV')
    and discount.DURATION_TYPE='30일 이상'
    and car.CAR_ID not in (
        select CAR_ID from CAR_RENTAL_COMPANY_RENTAL_HISTORY
        where START_DATE<='2022-11-30'
            and END_DATE>='2022-11-01'
    )
having FEE >= 500000 and FEE < 2000000
order by FEE desc, car.CAR_TYPE asc, car.CAR_ID desc;