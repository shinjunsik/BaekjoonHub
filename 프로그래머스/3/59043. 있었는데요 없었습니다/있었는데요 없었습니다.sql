-- 코드를 입력하세요
SELECT o.ANIMAL_ID, o.NAME
from ANIMAL_OUTS o
inner join ANIMAL_INS i
    on o.ANIMAL_ID=i.ANIMAL_ID
where i.DATETIME>o.DATETIME
order by i.DATETIME asc;