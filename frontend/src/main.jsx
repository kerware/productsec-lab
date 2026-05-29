import React, { useEffect, useState } from 'react';
import { createRoot } from 'react-dom/client';
import './style.css';

const API_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080';

function App() {
  const [products, setProducts] = useState([]);
  const [query, setQuery] = useState('');
  const [form, setForm] = useState({ reference: '', name: '', description: '', price: 0, stock: 0, category: 'ACCESSORY', internalNote: '', ownerUsername: 'student' });

  async function loadProducts() {
    const endpoint = query ? `/api/products/search?q=${encodeURIComponent(query)}` : '/api/products';
    const response = await fetch(`${API_URL}${endpoint}`);
    setProducts(await response.json());
  }

  useEffect(() => { loadProducts(); }, []);

  async function createProduct(event) {
    event.preventDefault();
    await fetch(`${API_URL}/api/products`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(form)
    });
    setForm({ ...form, reference: '', name: '', description: '', price: 0, stock: 0, internalNote: '' });
    await loadProducts();
  }

  async function deleteProduct(id) {
    await fetch(`${API_URL}/api/products/${id}`, {
      method: 'DELETE',
      headers: { 'X-ROLE': localStorage.getItem('role') || 'ADMIN' }
    });
    await loadProducts();
  }

  return <main className="container">
    <h1>ProductSec Lab</h1>
    <p className="lead">Gestion de fiches produits - version initiale volontairement vulnérable.</p>

    <section className="card">
      <h2>Recherche</h2>
      <input value={query} onChange={e => setQuery(e.target.value)} placeholder="Nom ou description" />
      <button onClick={loadProducts}>Rechercher</button>
      <p className="hint">Test pédagogique SQLi : saisir <code>%') or '1'='1</code> puis observer le comportement.</p>
    </section>

    <section className="card">
      <h2>Créer une fiche produit</h2>
      <form onSubmit={createProduct} className="grid">
        <input placeholder="Référence" value={form.reference} onChange={e => setForm({...form, reference: e.target.value})} />
        <input placeholder="Nom" value={form.name} onChange={e => setForm({...form, name: e.target.value})} />
        <input placeholder="Prix" type="number" value={form.price} onChange={e => setForm({...form, price: Number(e.target.value)})} />
        <input placeholder="Stock" type="number" value={form.stock} onChange={e => setForm({...form, stock: Number(e.target.value)})} />
        <input placeholder="Catégorie" value={form.category} onChange={e => setForm({...form, category: e.target.value})} />
        <textarea placeholder="Description" value={form.description} onChange={e => setForm({...form, description: e.target.value})}></textarea>
        <textarea placeholder="Note interne" value={form.internalNote} onChange={e => setForm({...form, internalNote: e.target.value})}></textarea>
        <button type="submit">Créer</button>
      </form>
    </section>

    <section className="card">
      <h2>Produits</h2>
      <div className="products">
        {products.map(p => <article key={p.id} className="product">
          <h3>{p.reference} - {p.name}</h3>
          <p><strong>Prix :</strong> {p.price} €</p>
          <p><strong>Stock :</strong> {p.stock}</p>
          <p><strong>Catégorie :</strong> {p.category}</p>
          <div className="description" dangerouslySetInnerHTML={{ __html: p.description }} />
          <p className="internal"><strong>Note interne exposée :</strong> {p.internalNote}</p>
          <button onClick={() => deleteProduct(p.id)}>Supprimer</button>
        </article>)}
      </div>
    </section>
  </main>;
}

createRoot(document.getElementById('root')).render(<App />);
