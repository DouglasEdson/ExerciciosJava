	public class Livro {

		String titulo;
		String autor;
		int anoPublicacao;

		Livro(String titulo, String autor, int anoPublicacao) {
			this.titulo = titulo;
			this.autor = autor;
			this.anoPublicacao = anoPublicacao;
	}
			void exibirInfo(){

				System.out.println("Titúlo: " + titulo +" Autor: "+autor+ "Ano de Publicação: " + anoPublicacao);
			}

			public static void main(String[] args){

				Livro livro = new Livro ("Construtores-Java","Copilot ",2025);
				livro.exibirInfo();
			}
		}	