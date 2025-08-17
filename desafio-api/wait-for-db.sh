#!/bin/sh
set -e

host="$1"
shift
cmd="$@"

echo "Esperando o banco de dados em $host..."
until mysqladmin ping -h "$host" -u "$DB_USER" -p"$DB_PASSWORD" >/dev/null 2>&1; do
  echo "Banco de dados não disponível - aguardando 2s..."
  sleep 2
done

echo "Banco de dados pronto! Iniciando aplicação..."
exec $cmd
