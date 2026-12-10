-- 코드를 입력하세요
SELECT BOOK_ID, AUTHOR_NAME, PUBLISHED_DATE
from BOOK b
inner join AUTHOR a
    on a.AUTHOR_ID=b.AUTHOR_ID
where CATEGORY='경제'
order by PUBLISHED_DATE asc;