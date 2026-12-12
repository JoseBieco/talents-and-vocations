# Talents & Vocations

![Talents & Vocations Logo](assets/images/talentsvocations_logo.jpg)

## Objetivo
O **Talents & Vocations** é um mod para Minecraft focado em expandir a progressão do jogador através de um sistema de árvores de talentos, vocações (classes) e barras de XP por atividade. O objetivo é oferecer uma experiência de RPG imersiva mantendo a essência "vanilla", permitindo aos jogadores evoluir suas atividades jogando naturalmente e investir seus níveis de experiência (XP) na compra de Pontos de Talento (PT) para desbloquear habilidades e buffs exclusivos.

## O Que o Mod Oferece (v3.0.0)
![Talents & Vocations](assets/images/talentsvocations_v2_banner.jpg)

- **Atividades (Barras de XP) — Novidade v3.0.0:** 14 barras de XP próprias (Lenhador, Mineração, Pesca, Combate...) que sobem jogando, com 5 marcos de escolha cada e 140 bônus no total.
- **Árvores de Talentos Customizadas:** 10 árvores completas contendo no total 145 nós.
- **Sistema de Progressão (XP para PT):** Os jogadores convertem níveis de XP diretamente em Pontos de Talento através da interface.
- **Classes Especializadas:** 9 classes principais voltadas para diferentes estilos de jogo e 1 árvore "Comum" focada em sobrevivência.
- **Multiclasse (Segunda Vocação):** Possibilidade de desbloquear e equipar uma classe secundária simultaneamente.
- **Interface Intuitiva (GUI):** Telas dedicadas com abas para visualização das árvores de talentos, atividades, compra de nós, verificação de requisitos e gerenciamento de classes.
- **Sistema de Respec:** Capacidade de reverter as escolhas de classe independentes (recuperando parte dos Pontos de Talento gastos) e zerar barras de atividade.

## Classes Disponíveis

O mod agora possui 9 classes principais e 1 árvore de sobrevivência universal:

![Classes Clássicas](assets/images/talentsvocations_classes.jpg)

1. 🌳 **Comum (Sobrevivência)**: *Sempre ativa para todos os jogadores e não é afetada por mudanças de classe.* (Aumento de vida, fôlego e resistência).
2. ⛏️ **Minerador**: Quebra mais rápida de blocos, minérios extras e visão no escuro.
3. 🌾 **Produtor (Fazendeiro)**: Colheita em área, drops extras de pecuária e aura de crescimento rápido.
4. 🧭 **Desbravador**: Mobilidade, redução de dano de queda e diminuição da exaustão (fome) ao correr.
5. ⚔️ **Guerreiro**: Combate corpo a corpo, dano com espadas/machados, repulsão e resistência a danos corporais.
6. 🏹 **Arqueiro**: Combate à distância, puxada rápida, e chance de poupar flechas.

### 🌟 Novas Classes (A partir da v2.0.0)

![Novas Classes](assets/images/talentsvocations_v2_newclasses.jpg)

7. 🔱 **Pescador / Navegante**: Especialista do oceano. Ganha bônus de pesca rápida, barco acelerado e aumento de dano usando Tridente.
8. 🐺 **Domador**: Mestre das feras. Concede bônus passivos de vida/dano e utilidade para lobos, cavalos, golens e gatos.
9. 🧱 **Construtor**: Focado em blocos baratos e construção ágil. Alcance extra e economia de materiais na construção e andaimes.
10. 🔨 **Artífice**: Otimização na bigorna, reparo mais eficiente e encantamento facilitado.

## Resumo dos Buffs e Balanceamento

![Balanceamento](assets/images/talentsvocations_v2_balance.jpg)

Para garantir que o acúmulo de duas classes (Multiclasse) e os bônus de Atividades não quebrem o jogo, o sistema é estritamente balanceado:
- **Encantamentos**: Bônus percentuais do mod são aplicados *depois* e *multiplicativamente* aos encantamentos vanilla.
- **Limites de Combate**: No máximo **50% de redução de dano** em combate.
- **Dano de Queda e Durabilidade**: Teto de 60% de mitigação para quedas e máximo de 50% de chance global de poupar durabilidade de ferramentas.

## 📊 Atividades: Barras de XP Próprias (v3.0.0)

![Atividades v3.0](assets/images/talentsvocations_v3_activities.jpg)

Além das classes, cada jogador tem **14 barras de XP de atividade**, separadas do XP vanilla. Elas sobem sozinhas enquanto você joga: cortar madeira enche a barra de Lenhador, minerar enche a de Mineração e assim por diante. O XP vanilla continua igual e segue sendo usado para comprar Pontos de Talento.

### Interface das Atividades

![Aba de Atividades — Visão Geral](assets/images/atividades.png)

*Aba **Atividades** (ícone de frasco de XP na tela de talentos): acompanhe nível, barra de XP e marcos de todas as 14 atividades.*

![Detalhe da Atividade Pesca](assets/images/atividades-pesca.png)

*Tela de detalhe de uma atividade (exemplo: Pesca), mostrando os 5 marcos (níveis 10 a 50), as escolhas de bônus e a opção de zerar a barra.*

### Como funciona

- **Onde ver:** na tela de talentos (tecla **K**), aba **Atividades** (ícone de frasco de XP). Cada atividade aparece como um bloco com o nível, os 5 marcos e a barra de progresso. Clique num bloco para abrir o detalhe.
- **Níveis:** cada barra vai até o **nível 50**. A curva é o triplo da curva de XP vanilla, então sobe um pouco mais devagar.
- **Marcos:** nos níveis **10, 20, 30, 40 e 50** você escolhe **1 de 2 bônus**. A opção de cima fica acima da barra e a de baixo, abaixo dela. O bloco mostra um **!** quando há escolha pendente.
- **Escolher:** clique duas vezes na opção (o primeiro clique marca, o segundo confirma). A escolha é definitiva para aquela barra.
- **Nível 10:** a opção de cima é sempre **Aprendiz Dedicado** (+50% de XP naquela atividade).
- **Zerar barra:** custa **30 níveis de XP vanilla** e apaga o XP e todas as escolhas daquela atividade, para recomeçar com outras opções. Pede confirmação em dois cliques.
- **Persistência:** as barras e escolhas ficam salvas no jogador e não se perdem ao morrer.

| Nível | XP total na barra |
|---|---|
| 10 | 480 |
| 20 | 1.650 |
| 30 | 4.185 |
| 40 | 8.760 |
| 50 | 16.035 |

### Como ganhar XP em cada atividade

| Atividade | Como ganhar XP |
|---|---|
| 🪓 Lenhador | Quebrar troncos: **2 XP** |
| ⛏️ Mineração | Quebrar minérios: **6 XP** |
| 🪏 Escavação | Quebrar blocos de pá (terra, areia, cascalho...) **usando uma pá**: **1 XP** |
| 🌾 Agricultura | Colher plantas maduras: **2 XP** |
| 🐄 Criação | Fazer animais procriarem: **10 XP** por filhote |
| 🎣 Pesca | Pescar qualquer coisa: **8 XP** |
| 🍳 Culinária | Tirar comida pronta da fornalha, defumador ou fogueira: **2 XP** por unidade |
| ⚗️ Alquimia | Tirar uma poção do suporte de poções: **4 XP** por poção |
| ✨ Encantamento | Encantar na mesa: **4 XP** por lápis gasto · usar a bigorna: **4 XP** |
| 💰 Comércio | Cada troca com aldeão ou mercador ambulante: **3 XP** |
| ⚔️ Combate | Matar monstros (qualquer arma): metade da vida máxima do monstro, mínimo **2 XP** |
| 🏹 Arqueirismo | Matar qualquer criatura com flecha: metade da vida máxima dela, mínimo **2 XP** |
| 🧭 Exploração | **2 XP** a cada 64 blocos andados · **20 XP** na primeira visita a cada bioma |
| 🧱 Construção | Colocar blocos: **1 XP** por bloco |

### Tipos de bônus

- **Rendimento:** chance de item extra (tronco, minério, peixe, colheita, filhote, poção...).
- **Ferramenta:** chance de a ferramenta da atividade não gastar durabilidade (respeita o teto global de 50%).
- **Na hora da ação:** efeitos de poção (Pressa, Força, Visão Noturna...) ou orbes de XP vanilla a cada ação da atividade.
- **Permanentes:** vida máxima, armadura, velocidade, alcance, sorte, fôlego e outros atributos, que saem ao zerar a barra.
- **Únicos:** comportamentos próprios, como imunidade a veneno, bigorna que não estraga ou fantasmas que não aparecem.

Bônus do mesmo tipo na mesma barra se somam (ex.: as três opções de desconto do Comércio chegam a 30%). Os descontos de bigorna e comércio também se somam aos do Artífice. Na economia de blocos, vale a maior chance entre a Construção e o Construtor.

### Todos os bônus

<details>
<summary>🪓 <b>Lenhador</b></summary>

| Marco | Opção de cima | Opção de baixo |
|---|---|---|
| 10 | **Aprendiz Dedicado**: +50% de XP nesta atividade. | **Tronco Extra**: 20% de chance de um tronco a mais ao cortar madeira. |
| 20 | **Ritmo de Lenhador**: Cortar um tronco dá Pressa I por 6 s. | **Seiva Doce**: 25% de chance de soltar 3 de XP vanilla ao cortar um tronco. |
| 30 | **Floresta Generosa**: Mais 20% de chance de tronco extra. | **Passo da Mata**: +5% de velocidade de movimento. |
| 40 | **Machado Afiado**: Machados cortam troncos 30% mais rápido. | **Fio Conservado**: 30% de chance de o machado não gastar durabilidade. |
| 50 | **Raízes Profundas**: +2 corações de vida máxima. | **Rei da Floresta**: Mais 30% de chance de tronco extra. |

</details>

<details>
<summary>⛏️ <b>Mineração</b></summary>

| Marco | Opção de cima | Opção de baixo |
|---|---|---|
| 10 | **Aprendiz Dedicado**: +50% de XP nesta atividade. | **Picareta Afiada**: Picaretas quebram blocos 15% mais rápido. |
| 20 | **Olhos de Toupeira**: Quebrar um minério dá Visão Noturna por 20 s. | **Pepita Brilhante**: 30% de chance de soltar 4 de XP vanilla ao quebrar um minério. |
| 30 | **Veio Farto**: 15% de chance de um item a mais ao quebrar minério. | **Febre do Ouro**: 30% de chance de Pressa II por 5 s ao quebrar minério. |
| 40 | **Picareta Conservada**: 30% de chance de a picareta não gastar durabilidade. | **Couro de Pedra**: +2 de armadura. |
| 50 | **Pés de Bigorna**: +25% de resistência a repulsão. | **Sorte de Garimpeiro**: 3% de chance de um diamante ao quebrar qualquer minério. |

</details>

<details>
<summary>🪏 <b>Escavação</b></summary>

| Marco | Opção de cima | Opção de baixo |
|---|---|---|
| 10 | **Aprendiz Dedicado**: +50% de XP nesta atividade. | **Peneira**: 20% de chance de sílex extra ao cavar cascalho. |
| 20 | **Pá Ligeira**: Cavar com pá dá Pressa I por 5 s. | **Garimpo**: 4% de chance de uma pepita de ouro ao cavar. |
| 30 | **Pá Conservada**: 30% de chance de a pá não gastar durabilidade. | **Terra Solta**: 15% de chance de um bloco a mais ao cavar. |
| 40 | **Queda Macia**: Cai 3 blocos a mais sem tomar dano. | **Passo Firme**: Sobe meio bloco a mais sem pular. |
| 50 | **Arqueólogo**: 2% de chance de uma esmeralda ao cavar. | **Terraplanagem**: Mais 30% de chance de um bloco a mais ao cavar. |

</details>

<details>
<summary>🌾 <b>Agricultura</b></summary>

| Marco | Opção de cima | Opção de baixo |
|---|---|---|
| 10 | **Aprendiz Dedicado**: +50% de XP nesta atividade. | **Colheita Dupla**: 20% de chance de um item a mais ao colher uma planta madura. |
| 20 | **Terra Fértil**: 25% de chance de soltar 2 de XP vanilla ao colher. | **Colheita Farta**: Colher uma planta madura recupera 1 ponto de fome. |
| 30 | **Safra Cheia**: Mais 20% de chance de item extra na colheita. | **Enxada Conservada**: 30% de chance de a enxada não gastar durabilidade. |
| 40 | **Sol no Rosto**: 20% de chance de Regeneração I por 3 s ao colher. | **Celeiro**: 30% de chance de farinha de osso ao colher. |
| 50 | **Toque Verde**: Colher faz as plantas em volta crescerem um estágio. | **Vida do Campo**: +2 corações de vida máxima. |

</details>

<details>
<summary>🐄 <b>Criação</b></summary>

| Marco | Opção de cima | Opção de baixo |
|---|---|---|
| 10 | **Aprendiz Dedicado**: +50% de XP nesta atividade. | **Ninhada**: 20% de chance de um filhote a mais ao procriar. |
| 20 | **Parto Recompensado**: Procriar sempre solta 5 de XP vanilla. | **Calor do Rebanho**: Procriar dá Regeneração I por 10 s. |
| 30 | **Família Grande**: Mais 15% de chance de filhote extra. | **Crescimento Rápido**: Filhotes que você faz nascer crescem na metade do tempo. |
| 40 | **Pé de Coelho**: +1 de sorte. | **Leite Fresco**: +1 coração de vida máxima. |
| 50 | **Criador Lendário**: Mais 25% de chance de filhote extra. | **Amor em Dobro**: Os pais podem procriar de novo na metade do tempo. |

</details>

<details>
<summary>🎣 <b>Pesca</b></summary>

| Marco | Opção de cima | Opção de baixo |
|---|---|---|
| 10 | **Aprendiz Dedicado**: +50% de XP nesta atividade. | **Rede Cheia**: 20% de chance de vir uma cópia extra do que você pescou. |
| 20 | **Isca Encantada**: 50% de chance de soltar 3 de XP vanilla ao pescar. | **Dia de Sorte**: Pescar dá Sorte por 60 s. |
| 30 | **Cardume**: Mais 15% de chance de cópia extra. | **Vara Conservada**: 30% de chance de a vara não gastar durabilidade. |
| 40 | **Barbatanas**: +20% de velocidade de nado. | **Fôlego de Baiacu**: +1 de fôlego debaixo d'água. |
| 50 | **Maré da Sorte**: 5% de chance de um tesouro do mar ao pescar. | **Filho do Mar**: Pescar dá Força do Conduíte por 60 s. |

</details>

<details>
<summary>🍳 <b>Culinária</b></summary>

| Marco | Opção de cima | Opção de baixo |
|---|---|---|
| 10 | **Aprendiz Dedicado**: +50% de XP nesta atividade. | **Tempero Caseiro**: Carnes e peixes assados dão 25% a mais de saturação. |
| 20 | **Cheirinho Bom**: 25% de chance de soltar 2 de XP vanilla ao tirar comida da fornalha. | **Porção Extra**: 10% de chance de uma comida a mais ao tirar da fornalha. |
| 30 | **Banquete**: Comer carne ou peixe assado cura 1 coração. | **Mão de Forno**: Fica em chamas 30% menos tempo. |
| 40 | **Sopa Revigorante**: Ensopados e sopas dão Regeneração I por 5 s. | **Fornada Grande**: Mais 15% de chance de comida extra. |
| 50 | **Chef**: Qualquer comida dá 20% a mais de saturação. | **Paladar Fino**: +2 corações de vida máxima. |

</details>

<details>
<summary>⚗️ <b>Alquimia</b></summary>

| Marco | Opção de cima | Opção de baixo |
|---|---|---|
| 10 | **Aprendiz Dedicado**: +50% de XP nesta atividade. | **Infusão Longa**: Poções bebidas duram 25% a mais. |
| 20 | **Vapores Mágicos**: 30% de chance de soltar 3 de XP vanilla ao tirar uma poção do suporte. | **Relógio de Bolso**: Poções bebidas duram mais 25%. |
| 30 | **Destilação**: 10% de chance de uma poção a mais ao tirar do suporte. | **Gole Restaurador**: Beber qualquer poção cura 2 corações. |
| 40 | **Sangue Alquímico**: Imune a Veneno. | **Lágrima Vital**: +1 coração de vida máxima. |
| 50 | **Fórmula Mestra**: Efeitos nível I das poções que você bebe viram nível II. | **Pedra Filosofal**: 15% de chance de a poção não ser gasta ao beber. |

</details>

<details>
<summary>✨ <b>Encantamento</b></summary>

| Marco | Opção de cima | Opção de baixo |
|---|---|---|
| 10 | **Aprendiz Dedicado**: +50% de XP nesta atividade. | **Martelo Leve**: A bigorna custa 20% menos níveis. |
| 20 | **Lápis Poupado**: 25% de chance de não gastar lápis-lazúli na mesa de encantamento. | **Faísca Arcana**: 25% de chance de soltar 5 de XP vanilla ao encantar ou usar a bigorna. |
| 30 | **Bigorna Gasta**: A bigorna custa mais 10% menos níveis. | **Bigorna Resistente**: Bigornas não estragam quando você as usa. |
| 40 | **Toque da Fortuna**: +1 de sorte. | **Erudito**: 50% de chance de recuperar 1 nível ao encantar na mesa. |
| 50 | **Arcanista**: 25% de chance de recuperar todos os níveis gastos na mesa. | **Lápis Eterno**: Mais 50% de chance de não gastar lápis-lazúli. |

</details>

<details>
<summary>💰 <b>Comércio</b></summary>

| Marco | Opção de cima | Opção de baixo |
|---|---|---|
| 10 | **Aprendiz Dedicado**: +50% de XP nesta atividade. | **Freguês Fiel**: Aldeões cobram 10% menos. |
| 20 | **Aperto de Mão**: 50% de chance de soltar 3 de XP vanilla a cada troca. | **Pechincha**: Aldeões cobram mais 10% menos. |
| 30 | **Reabastecer**: 10% de chance de a oferta se renovar após a troca. | **Herói da Vila**: Trocar dá Herói da Vila por 60 s. |
| 40 | **Cliente VIP**: Aldeões cobram mais 10% menos. | **Caixeiro Viajante**: +5% de velocidade de movimento. |
| 50 | **Mercador Nato**: 10% de chance de ganhar uma esmeralda a cada troca. | **Brinde**: 15% de chance de receber o item da troca em dobro. |

</details>

<details>
<summary>⚔️ <b>Combate</b></summary>

| Marco | Opção de cima | Opção de baixo |
|---|---|---|
| 10 | **Aprendiz Dedicado**: +50% de XP nesta atividade. | **Estômago de Ferro**: Comer olho de aranha não envenena. |
| 20 | **Fúria**: Matar um monstro dá Força I por 5 s. | **Espólio**: 30% de chance de soltar 3 de XP vanilla ao matar um monstro. |
| 30 | **Lâmina Conservada**: 30% de chance de a espada não gastar durabilidade. | **Couraça**: +2 de armadura. |
| 40 | **Sede de Sangue**: Matar um monstro cura 1 coração. | **Postura Firme**: +20% de resistência a repulsão. |
| 50 | **Golpe Mortal**: +1,5 de dano de ataque. | **Veterano**: +3 corações de vida máxima. |

</details>

<details>
<summary>🏹 <b>Arqueirismo</b></summary>

| Marco | Opção de cima | Opção de baixo |
|---|---|---|
| 10 | **Aprendiz Dedicado**: +50% de XP nesta atividade. | **Aljava Leve**: 20% de chance de não gastar a flecha. |
| 20 | **Recuo Ágil**: Matar com flecha dá Velocidade I por 5 s. | **Troféu**: 30% de chance de soltar 3 de XP vanilla ao matar com flecha. |
| 30 | **Corda Conservada**: 30% de chance de arco e besta não gastarem durabilidade. | **Flechas Recuperadas**: Mais 15% de chance de não gastar a flecha. |
| 40 | **Ponta Afiada**: Flechas causam 15% a mais de dano. | **Passo de Caçador**: Anda 30% mais rápido agachado. |
| 50 | **Olho de Águia**: Flechas causam mais 25% de dano. | **Sombra**: Matar com flecha dá Invisibilidade por 8 s. |

</details>

<details>
<summary>🧭 <b>Exploração</b></summary>

| Marco | Opção de cima | Opção de baixo |
|---|---|---|
| 10 | **Aprendiz Dedicado**: +50% de XP nesta atividade. | **Fôlego de Viajante**: Correr gasta 25% menos fome. |
| 20 | **Pés Ligeiros**: +5% de velocidade de movimento. | **Achados do Caminho**: 30% de chance de soltar 2 de XP vanilla a cada trecho andado ou bioma novo. |
| 30 | **Pouso Leve**: Cai 3 blocos a mais sem tomar dano. | **Mergulhador**: +1 de fôlego debaixo d'água. |
| 40 | **Mochileiro**: Correr gasta mais 25% menos fome. | **Olhar Distante**: A cada trecho andado ou bioma novo, Visão Noturna por 40 s. |
| 50 | **Andarilho**: +10% de velocidade de movimento. | **Noites Tranquilas**: Fantasmas não aparecem para você, mesmo sem dormir. |

</details>

<details>
<summary>🧱 <b>Construção</b></summary>

| Marco | Opção de cima | Opção de baixo |
|---|---|---|
| 10 | **Aprendiz Dedicado**: +50% de XP nesta atividade. | **Mão Econômica**: 10% de chance de não gastar o bloco colocado. |
| 20 | **Braço Longo**: +1 bloco de alcance. | **Obra Paga**: 10% de chance de soltar 1 de XP vanilla por bloco colocado. |
| 30 | **Sobras da Obra**: Mais 10% de chance de não gastar o bloco. | **Andaime**: Anda 30% mais rápido agachado. |
| 40 | **Vara de Medir**: +1 bloco de alcance. | **Mestre de Obras**: Colocar um bloco dá Velocidade I por 3 s. |
| 50 | **Grande Arquiteto**: +2 blocos de alcance. | **Material Infinito**: Mais 20% de chance de não gastar o bloco. |

</details>

> Ainda não há proteção contra farms (ex.: colocar e quebrar o mesmo bloco). Os números são valores iniciais para playtest.

## Como Funciona a Compra de Pontos (PT) e Interface

![Sistema de Progressão](assets/images/talentsvocations_gui.jpg)

- **Conversão Base**: A cada **5 Níveis de XP** normais, você pode convertê-los em **1 Ponto de Talento (PT)** através da interface do mod (ou converter tudo de uma vez).
- Ao clicar em um nó na árvore de sua classe, você verá os requisitos e o custo no painel lateral. Se possuir PTs e cumprir os requisitos, um clique duplo desbloqueia o talento.

![Árvore de Talentos Comum e Conversão de XP](assets/images/talentos-comum.png)

*Interface da árvore **Comum** com visualização de nós, progresso total e botões de conversão de níveis de XP em Pontos de Talento.*

## Mudança de Classes e Multiclasse

![Sistema de Multiclasse](assets/images/talentsvocations_v2_multiclass.jpg)

**Escolha Inicial e Respec (Troca de Classe):**
- A primeira escolha de classe do jogador é totalmente gratuita.
- Caso deseje mudar, é possível realizar a troca de classe na aba dedicada pagando uma taxa em níveis de XP.
- O mod devolve **25%** dos PT (Pontos de Talento) já gastos naquela classe, permitindo um "re-start" acelerado.
- A sua **Árvore Comum (Sobrevivência) nunca sofre reset**, mantendo seu progresso base intacto!

![Tela de Escolha e Troca de Classe](assets/images/talentos-escolha.png)

*Tela de escolha e troca de classe exibindo raiz, capstone, taxa em níveis de XP e reembolso de Pontos de Talento.*

**Multiclasse (Segunda Vocação):**
- Jogadores que atingirem o **"capstone"** (nó final) da classe primária podem comprar a habilidade `Segunda Vocação` (na árvore Comum), liberando um espaço para uma classe Secundária.
- Ambas evoluem simultaneamente. Contudo, a classe secundária tem sua árvore inteira disponível **exceto** o capstone, que é benefício exclusivo da classe principal.
