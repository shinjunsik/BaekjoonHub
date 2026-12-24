-- 코드를 작성해주세요
select
    info.id, 
    name.fish_name,
    info.length
from fish_info info
left join fish_name_info name
    on info.fish_type=name.fish_type
where (info.fish_type, info.length) 
    in (
        select fish_type, max(length)
        from fish_info
        group by fish_type
    )
order by id asc;