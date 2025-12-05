/**
 * Composant Alpine.js pour gérer les comptes d'un client
 */
function clientAccounts() {
    return {
        clientId: '',
        client: null,
        accounts: [],
        loading: false,
        newAccount: {
            name: '',
            accountType: '',
            initialBalance: 0
        },

        /**
         * Initialise les données au chargement
         */
        async loadData() {
            await this.loadClient();
            await this.loadAccounts();
        },

        /**
         * Charge les informations du client
         */
        async loadClient() {
            try {
                const response = await fetch('/clients');
                const clients = await response.json();
                this.client = clients.find(c => c.id === this.clientId);
            } catch (error) {
                console.error('Erreur chargement client:', error);
            }
        },

        /**
         * Charge la liste des comptes du client
         */
        async loadAccounts() {
            this.loading = true;
            try {
                const response = await fetch(`/accounts/client/${this.clientId}`);

                if (response.ok) {
                    this.accounts = await response.json();
                } else if (response.status === 404) {
                    this.accounts = [];
                }
            } catch (error) {
                console.error('Erreur chargement comptes:', error);
            } finally {
                this.loading = false;
            }
        },

        /**
         * Crée un nouveau compte
         */
        async createAccount() {
            this.loading = true;

            const data = {
                name: this.newAccount.name,
                clientId: this.clientId,
                accountType: this.newAccount.accountType,
                initialBalance: parseFloat(this.newAccount.initialBalance)
            };

            try {
                const response = await fetch('/accounts', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify(data)
                });

                if (response.ok) {
                    // Réinitialiser le formulaire
                    this.newAccount = { name: '', accountType: '', initialBalance: 0 };

                    // Recharger la liste des comptes
                    await this.loadAccounts();

                    alert('✅ Compte créé avec succès !');
                } else {
                    const error = await response.json();

                    let errorMessage = 'Erreur : ';
                    if (error.errors) {
                        const fieldErrors = Object.entries(error.errors)
                            .map(([field, message]) => `${field}: ${message}`)
                            .join('\n');
                        errorMessage += '\n' + fieldErrors;
                    } else if (error.message) {
                        errorMessage += error.message;
                    } else {
                        errorMessage += 'Impossible de créer le compte';
                    }

                    alert(errorMessage);
                }
            } catch (error) {
                alert('Erreur réseau : ' + error.message);
            } finally {
                this.loading = false;
            }
        },

        /**
         * Formate un nombre en euros
         */
        formatBalance(balance) {
            return new Intl.NumberFormat('fr-FR', {
                style: 'currency',
                currency: 'EUR'
            }).format(balance);
        }
    }
}