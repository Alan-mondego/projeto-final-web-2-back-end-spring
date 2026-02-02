markdown
# CondoGestão - Sistema de Gestão de Condomínios

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2+-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![Java](https://img.shields.io/badge/Java-17-007396?style=for-the-badge&logo=java&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-6.4.4-59666C?style=for-the-badge&logo=hibernate&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Node.js](https://img.shields.io/badge/Node.js-20+-339933?style=for-the-badge&logo=nodedotjs&logoColor=white)

Sistema completo para gestão de condomínios com módulos para síndicos e moradores.

## 📋 Sobre o Projeto

O CondoGestão é um sistema web desenvolvido para facilitar a administração de condomínios residenciais, oferecendo funcionalidades tanto para síndicos quanto para moradores.

### 🎯 Funcionalidades Principais

#### **Para Síndicos:**
- ✅ Cadastro e gestão de moradores
- ✅ Gerenciamento de blocos e apartamentos
- ✅ Lançamento e controle de multas
- ✅ Publicação de avisos e advertências
- ✅ Relatórios financeiros
- ✅ Exportação de dados

#### **Para Moradores:**
- ✅ Visualização de multas pendentes
- ✅ Histórico de pagamentos
- ✅ Recebimento de avisos
- ✅ Atualização de dados pessoais
- ✅ Alteração de senha

## 🏗️ Arquitetura do Projeto
condominio/
├── src/
│ ├── main/java/com/condominio/
│ │ ├── config/ # Configurações do Spring
│ │ ├── controller/ # Controladores REST
│ │ ├── dto/ # Data Transfer Objects
│ │ ├── models/ # Entidades JPA
│ │ │ └── repository/ # Repositórios Spring Data JPA
│ │ └── services/ # Lógica de negócio
│ │ └── impl/ # Implementações dos serviços
│ └── main/resources/ # Arquivos de configuração
├── target/ # Artefatos compilados
└── frontend/ # Interface web (Node.js + EJS)

text

## 🚀 Tecnologias Utilizadas

### Backend (Spring Boot 3.2+)
- **Java 17+** - Linguagem principal
- **Spring Boot** - Framework principal
- **Spring Security** - Autenticação e autorização
- **Spring Data JPA** - Persistência de dados
- **Hibernate** - ORM
- **MySQL 8.0** - Banco de dados
- **Maven** - Gerenciamento de dependências

### Frontend
- **Node.js** - Runtime JavaScript
- **Express.js** - Framework web
- **EJS** - Template engine
- **CSS3** - Estilização
- **JavaScript** - Interatividade

## 📦 Instalação e Configuração

### Pré-requisitos
- Java 17 ou superior
- Maven 3.8+
- MySQL 8.0+
- Node.js 20+
- Git

### Passo 1: Clone o repositório
```bash
git clone https://github.com/seu-usuario/condogestao.git
cd condogestao