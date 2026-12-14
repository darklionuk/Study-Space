-- Run in Supabase Dashboard > SQL Editor.
-- Matches the table/bucket names used by the previous StudySpace web starter.

create table if not exists public.modules (
  id uuid primary key default gen_random_uuid(),
  user_id uuid not null references auth.users(id) on delete cascade,
  code text not null,
  name text not null,
  color text not null default '#3978f6',
  created_at timestamptz not null default now(),
  unique(user_id, code)
);

create table if not exists public.materials (
  id uuid primary key default gen_random_uuid(),
  user_id uuid not null references auth.users(id) on delete cascade,
  module_id uuid not null references public.modules(id) on delete cascade,
  title text not null,
  category text not null default 'Lecture Slides',
  file_name text not null,
  storage_path text not null,
  mime_type text,
  size_bytes bigint not null default 0,
  created_at timestamptz not null default now()
);

alter table public.modules enable row level security;
alter table public.materials enable row level security;

drop policy if exists "Users manage their own modules" on public.modules;
create policy "Users manage their own modules"
on public.modules for all to authenticated
using (auth.uid() = user_id)
with check (auth.uid() = user_id);

drop policy if exists "Users manage their own materials" on public.materials;
create policy "Users manage their own materials"
on public.materials for all to authenticated
using (auth.uid() = user_id)
with check (auth.uid() = user_id);

insert into storage.buckets (id, name, public, file_size_limit)
values ('study-materials', 'study-materials', false, 52428800)
on conflict (id) do nothing;

drop policy if exists "Users upload into their own folder" on storage.objects;
create policy "Users upload into their own folder"
on storage.objects for insert to authenticated
with check (
  bucket_id = 'study-materials'
  and (storage.foldername(name))[1] = auth.uid()::text
);

drop policy if exists "Users read their own files" on storage.objects;
create policy "Users read their own files"
on storage.objects for select to authenticated
using (
  bucket_id = 'study-materials'
  and (storage.foldername(name))[1] = auth.uid()::text
);

drop policy if exists "Users update their own files" on storage.objects;
create policy "Users update their own files"
on storage.objects for update to authenticated
using (
  bucket_id = 'study-materials'
  and (storage.foldername(name))[1] = auth.uid()::text
)
with check (
  bucket_id = 'study-materials'
  and (storage.foldername(name))[1] = auth.uid()::text
);

drop policy if exists "Users delete their own files" on storage.objects;
create policy "Users delete their own files"
on storage.objects for delete to authenticated
using (
  bucket_id = 'study-materials'
  and (storage.foldername(name))[1] = auth.uid()::text
);
