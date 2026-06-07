use tour_booking;

-- drop database tour_booking;

show tables;
-- 15 tables 
desc users;
desc destinations;
desc hotels;
desc package_hotels;
desc package_images;
desc package_itinerary;
desc tour_packages;
desc ai_queries;
desc bookings;
desc contact_messages;
desc notifications;
desc payments;
desc reviews;
desc travellers;
desc wishlist;

alter table destinations modify destination_name varchar(255) not null;
alter table package_images modify image_url varchar(255) not null;
alter table package_itinerary modify day_no int not null;
alter table bookings modify booking_no varchar(50) unique not null;
ALTER TABLE payments MODIFY COLUMN payment_mode ENUM('UPI','CARD','NET_BANKING','CASH');
ALTER TABLE ai_queries MODIFY ai_response LONGTEXT;
ALTER TABLE ai_queries MODIFY query_text LONGTEXT;

select * from users;
select * from destinations;
select * from tour_packages;
select * from package_images;
select * from package_itinerary;
select * from bookings;
select * from travellers;
select * from reviews;

select email,user_role
from users;
SELECT payment_mode
FROM payments;
INSERT INTO destinations
(created_on,is_active,last_updated,destination_name,country,state,city,description,best_season)
VALUES

(NOW(),1,NOW(),
'Goa',
'India',
'Goa',
'Panaji',
'Beautiful beaches and nightlife',
'November-February'),

(NOW(),1,NOW(),
'Manali',
'India',
'Himachal Pradesh',
'Manali',
'Hill station with snow activities',
'October-March'),

(NOW(),1,NOW(),
'Kashmir',
'India',
'Jammu & Kashmir',
'Srinagar',
'Paradise on earth',
'April-October'),

(NOW(),1,NOW(),
'Dubai',
'UAE',
'Dubai',
'Dubai',
'Luxury shopping and skyscrapers',
'November-March'),

(NOW(),1,NOW(),
'Bangkok',
'Thailand',
'Bangkok',
'Bangkok',
'Nightlife and temples',
'November-February');

INSERT INTO tour_packages
(
created_on,
is_active,
last_updated,
available_seats,
description,
duration_days,
end_date,
package_name,
price,
start_date,
status,
total_seats,
destination_id,
planner_id
)
VALUES

(
NOW(),1,NOW(),
30,
'5 Days Goa Beach Tour',
5,
'2026-12-15',
'Goa Explorer',
15000,
'2026-12-10',
'APPROVED',
30,
1,
2
),

(
NOW(),1,NOW(),
25,
'Snow Adventure Package',
6,
'2026-11-18',
'Manali Snow Special',
18000,
'2026-11-12',
'APPROVED',
25,
2,
2
),

(
NOW(),1,NOW(),
20,
'Heavenly Kashmir Tour',
7,
'2026-10-22',
'Kashmir Paradise',
25000,
'2026-10-15',
'APPROVED',
20,
3,
2
),

(
NOW(),1,NOW(),
15,
'Luxury Dubai Experience',
5,
'2026-09-10',
'Dubai Luxury Tour',
55000,
'2026-09-05',
'PENDING_APPROVAL',
15,
4,
2
),

(
NOW(),1,NOW(),
20,
'Thailand Budget Package',
6,
'2026-08-25',
'Bangkok Discovery',
35000,
'2026-08-19',
'REJECTED',
20,
5,
2
);