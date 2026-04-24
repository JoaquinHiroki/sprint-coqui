from kafka import KafkaConsumer
from datetime import datetime
from collections import defaultdict

BOOTSTRAP_SERVERS = "localhost:29092"

TOPICOS = [
    "notas",
    "bugs",
    "avisos-importantes",
    "gestion-pacientes",
    "gestion-citas",
    "visualizacion-estado",
]

COLORES = {
    "notas":                "\033[94m",
    "bugs":                 "\033[91m",
    "avisos-importantes":   "\033[93m",
    "gestion-pacientes":    "\033[92m",
    "gestion-citas":        "\033[96m",
    "visualizacion-estado": "\033[95m",
}
RESET = "\033[0m"
BOLD  = "\033[1m"
DIM   = "\033[2m"

contadores = defaultdict(int)

def color(topico):
    return COLORES.get(topico, "\033[97m")

def imprimir_mensaje(topico, particion, offset, valor):
    contadores[topico] += 1
    hora = datetime.now().strftime("%H:%M:%S")
    c = color(topico)
    print(f"\n{c}{BOLD}[{topico}]{RESET}  partición={particion}  offset={offset}  {DIM}{hora}{RESET}")
    print(f"  {valor}")
    print(f"  {DIM}Total recibidos en '{topico}': {contadores[topico]}{RESET}")

def imprimir_resumen():
    print(f"\n{BOLD}{'─'*50}")
    print("  Resumen de mensajes procesados")
    print(f"{'─'*50}{RESET}")
    for topico, count in sorted(contadores.items()):
        c = color(topico)
        print(f"  {c}{topico:<30}{RESET}  {BOLD}{count}{RESET}")
    print()

def main():
    print(f"\n{BOLD}Python Kafka Consumer{RESET}")
    print(f"{DIM}Conectando a {BOOTSTRAP_SERVERS}...{RESET}")
    print(f"{DIM}Tópicos: {', '.join(TOPICOS)}{RESET}\n")

    consumer = KafkaConsumer(
        *TOPICOS,
        bootstrap_servers=BOOTSTRAP_SERVERS,
        group_id="python-consumer-group",
        auto_offset_reset="latest",
        enable_auto_commit=True,
        value_deserializer=lambda m: m.decode("utf-8"),
    )

    print(f"{BOLD}Escuchando mensajes... (Ctrl+C para salir){RESET}\n")
    print("─" * 50)

    try:
        for msg in consumer:
            imprimir_mensaje(
                topico=msg.topic,
                particion=msg.partition,
                offset=msg.offset,
                valor=msg.value,
            )
    except KeyboardInterrupt:
        imprimir_resumen()
        print(f"{DIM}Consumer detenido.{RESET}")
    finally:
        consumer.close()

if __name__ == "__main__":
    main()
