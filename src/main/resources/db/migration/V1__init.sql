create table if not exists risk_events (
  id bigserial primary key,
  token varchar(128) not null,
  device_id varchar(128),
  ip varchar(64),
  created_at timestamptz not null default now()
);
create index if not exists risk_events_token_created_at_idx on risk_events (token, created_at desc);

create table if not exists risk_scores (
  id bigserial primary key,
  token varchar(128) not null,
  score int not null,
  tier varchar(16) not null,
  reasons text[] not null,
  created_at timestamptz not null default now()
);
create index if not exists risk_scores_token_created_at_idx on risk_scores (token, created_at desc);
