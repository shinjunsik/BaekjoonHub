-- 코드를 입력하세요
SELECT 
    car.CAR_ID,
    car.CAR_TYPE,
    car.DAILY_FEE*(100-discount.DISCOUNT_RATE)*30*0.01 as FEE
from CAR_RENTAL_COMPANY_CAR car
left join CAR_RENTAL_COMPANY_DISCOUNT_PLAN discount
    on car.CAR_TYPE=discount.CAR_TYPE
where (car.CAR_TYPE='SUV' or car.CAR_TYPE='세단')
    and (discount.DURATION_TYPE='30일 이상')
    and car.DAILY_FEE*(100-discount.DISCOUNT_RATE)*30*0.01>=500000 
    and car.DAILY_FEE*(100-discount.DISCOUNT_RATE)*30*0.01<2000000
    and car.CAR_ID not in (
        select CAR_ID from CAR_RENTAL_COMPANY_RENTAL_HISTORY
        where (START_DATE <='2022-11-30' and START_DATE>='2022-11-1')
            or (END_DATE>='2022-11-1' and END_DATE<='2022-11-30')
            or (START_DATE<='2022-11-01' and END_DATE>='2022-11-30')
    )
order by FEE desc, car.CAR_TYPE asc, car.CAR_ID desc;