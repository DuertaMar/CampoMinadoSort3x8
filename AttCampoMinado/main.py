import random

def campo_limpo(linhas: int, colunas: int):
  return [["[ ]" for _ in range(colunas)] for _ in range(linhas) ]

def random_bomba(linhas: int, colunas: int, prob=1/3):
  bomba = []
  for i in range(linhas):
    linha = []
    for j in range(colunas):
      if random.randint(1,3) > 2:
        linha.append("[X]")
      else:
        linha.append("[ ]")
    bomba.append(linha)
  return bomba

def imprimir_jogo(matriz):
  linhas = len(matriz)
  colunas = len(matriz[0])

  print("   "+" ".join(f"{c:3}" for c in range(1, colunas+1)))
  print("   +"+"---"*(colunas+3)+"--+")
  for i in range(linhas):
    conteudo =" ".join(f"{matriz[i][j]:>3}" for j in range(colunas))
    print(f"{i+1:>3} | {conteudo} | ")
  print("   +"+"---"*(colunas+3)+"--+")


def receber_valor(prompt:str, minimo:int, maximo:int) -> int:
  while True:
    try:
      valor = int(input(prompt))
      if minimo <= valor <= maximo:
        return valor
      print(f"Por favor, digite um número entre {minimo} e {maximo}.")
    except ValueError:
      print("Entrada inválida. Digite um número inteiro")

def confirmar_jogada(matriz_bomba,linha_1base: int, coluna_1base: int) -> bool:
  i = linha_1base -1
  j = coluna_1base -1
  return matriz_bomba[i][j] != "[X]"

def marcar_jogada(matriz_campo, linha_1base: int, coluna_1base: int):
  i = linha_1base -1
  j = coluna_1base - 1
  if matriz_campo[i][j] == "[ ]":
    matriz_campo[i][j]= "[-]"
    print(f"Posição Livre: [{linha_1base}][{coluna_1base}]")
  else:
    print("Posição ocupada.")

def main():
  max_linha, max_coluna = 3, 8
  print("Bem-vindo(a) ao Campo Minado!")
  while True:
    campo = campo_limpo(max_linha, max_coluna)
    bombas = random_bomba(max_linha, max_coluna, prob=1/3)
    vivo = True
    while vivo:
      imprimir_jogo(campo)
      num_linha = receber_valor(f"Escolha a Linha (1 a {max_linha}): ",1,max_linha)
      num_coluna = receber_valor(f"Escolha a coluna (1 a {max_coluna}): ",1,max_coluna)
      vivo = confirmar_jogada(bombas,num_linha, num_coluna)
      if not vivo:
        campo[num_linha-1][num_coluna-1] = "[B]"
        print("Você pisou numa bomba!")
        print("Seu campo: ")
        imprimir_jogo(campo)
        print("Bomba reais: ")
        imprimir_jogo(bombas)
      else:
        marcar_jogada(campo, num_linha, num_coluna)
        print("Você ainda está vivo. Continue!\n")
    continuar = receber_valor("Jogar novamente? 1=Sim | 0=Não: ",0,1)
    if continuar == 0:
     print("Até a próxima!")
     break
if __name__ == "__main__":
  main()