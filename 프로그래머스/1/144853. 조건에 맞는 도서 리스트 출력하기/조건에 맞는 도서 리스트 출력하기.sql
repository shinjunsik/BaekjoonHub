-- 코드를 입력하세요
select book_id, published_date
from book
where year(published_date)='2021'
    and category='인문';