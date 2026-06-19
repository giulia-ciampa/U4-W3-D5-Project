Ereditarietà: ho scelto di utilizzare la strategia JOINED
sebbene durante lo svolgimento del compito ho avuto qualche ripensamento
prima di convincermi del tutto. Ero indecisa tra la strategia JOINED e la SINGLE TABLE,
dal momento che le sottoclassi Libro e Rivista avevano molti attributi in comune con la
superclasse Catalogo e pochi attributi specifici.
Ho scelto però di utilizzare la strategia JOINED per una questione di vincoli, ho
pensato che un libro non può non avere un autore, dovevo metterlo per forza come nullable=false,
da qui mi sono convint che JOINED fosse la strategia corretta.

Relazioni:

- catalogo > prestiti --> OneToMany. Ho pensato che in questo caso il catalogo fosse uno,
  il sistema registra i prestiti di una singola biblioteca. I prestiti invece sono tanti,
  la biblioteca mette a disposizione tanti libri e riviste.

- utenti > prestiti -->OneToMany. qui ho pensato un po', all'inizio
  il mio ragionamento è stato "tanti utenti e tanti prestiti".
  Ho capito dopo che dovevo pensare in termini di record e cioè che un utente può avere più
  prestiti, ad esempio un singolo Utente nel tempo può prendere in prestito 1, 5, 10 libri diversi,
  ma un prestito specifico può essere intestato ad un solo utente alla volta, dal punto di vista
  del prestito, quindi, la relazione è ManyToOne.
