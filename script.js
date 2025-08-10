class EventTicket {
    constructor(eventName, ticketPrice, quantity, promoCode) {
        this.eventName = eventName;
        this.ticketPrice = parseFloat(ticketPrice);
        this.quantity = parseInt(quantity);
        this.promoCode = promoCode;
    }

    calculateBill() {
        return this.ticketPrice * this.quantity;
    }

    calculateDiscount() {
        const totalPrice = this.calculateBill();
        if (this.promoCode && this.promoCode.toUpperCase() === "EVENT10") {
            return totalPrice * 0.10; // 10% discount
        }
        return 0.0; // No discount
    }

    calculateVAT() {
        const totalPrice = this.calculateBill();
        const discount = this.calculateDiscount();
        const priceAfterDiscount = totalPrice - discount;
        return priceAfterDiscount * 0.13; // 13% VAT
    }

    getFinalAmount() {
        const totalPrice = this.calculateBill();
        const discount = this.calculateDiscount();
        const priceAfterDiscount = totalPrice - discount;
        const vat = this.calculateVAT();
        return priceAfterDiscount + vat;
    }

    getPriceAfterDiscount() {
        const totalPrice = this.calculateBill();
        const discount = this.calculateDiscount();
        return totalPrice - discount;
    }
}

// DOM Elements
const ticketForm = document.getElementById('ticketForm');
const receiptDiv = document.getElementById('receipt');
const newBookingBtn = document.getElementById('newBooking');

// Form submission handler
ticketForm.addEventListener('submit', function(e) {
    e.preventDefault();
    
    // Get form data
    const formData = new FormData(ticketForm);
    const eventName = formData.get('eventName').trim();
    const ticketPrice = formData.get('ticketPrice');
    const quantity = formData.get('quantity');
    const promoCode = formData.get('promoCode').trim();
    
    // Validate inputs
    if (!eventName || !ticketPrice || !quantity) {
        alert('Please fill in all required fields!');
        return;
    }
    
    if (parseFloat(ticketPrice) <= 0) {
        alert('Ticket price must be greater than 0!');
        return;
    }
    
    if (parseInt(quantity) <= 0) {
        alert('Number of tickets must be greater than 0!');
        return;
    }
    
    // Create EventTicket object
    const ticket = new EventTicket(eventName, ticketPrice, quantity, promoCode);
    
    // Display receipt
    displayReceipt(ticket);
    
    // Hide form and show receipt
    document.querySelector('.booking-form').style.display = 'none';
    receiptDiv.classList.remove('hidden');
    
    // Scroll to receipt
    receiptDiv.scrollIntoView({ behavior: 'smooth' });
});

// New booking button handler
newBookingBtn.addEventListener('click', function() {
    // Reset form
    ticketForm.reset();
    
    // Hide receipt and show form
    receiptDiv.classList.add('hidden');
    document.querySelector('.booking-form').style.display = 'block';
    
    // Scroll to top
    window.scrollTo({ top: 0, behavior: 'smooth' });
});

// Display receipt function
function displayReceipt(ticket) {
    const totalPrice = ticket.calculateBill();
    const discount = ticket.calculateDiscount();
    const priceAfterDiscount = ticket.getPriceAfterDiscount();
    const vat = ticket.calculateVAT();
    const finalAmount = ticket.getFinalAmount();
    
    // Update receipt content
    document.getElementById('receiptEventName').textContent = ticket.eventName;
    document.getElementById('receiptQuantity').textContent = ticket.quantity;
    document.getElementById('receiptTicketPrice').textContent = `Rs. ${ticket.ticketPrice.toFixed(2)}`;
    document.getElementById('receiptTotalPrice').textContent = `Rs. ${totalPrice.toFixed(2)}`;
    document.getElementById('receiptPriceAfterDiscount').textContent = `Rs. ${priceAfterDiscount.toFixed(2)}`;
    document.getElementById('receiptVAT').textContent = `Rs. ${vat.toFixed(2)}`;
    document.getElementById('receiptFinalAmount').textContent = `Rs. ${finalAmount.toFixed(2)}`;
    
    // Handle promo code display
    const promoCodeLine = document.getElementById('promoCodeLine');
    const discountLine = document.getElementById('discountLine');
    
    if (ticket.promoCode && ticket.promoCode.trim() !== '') {
        document.getElementById('receiptPromoCode').textContent = ticket.promoCode;
        promoCodeLine.classList.remove('hidden');
        
        if (discount > 0) {
            document.getElementById('receiptDiscount').textContent = `Rs. ${discount.toFixed(2)}`;
            discountLine.classList.remove('hidden');
        } else {
            discountLine.classList.add('hidden');
        }
    } else {
        promoCodeLine.classList.add('hidden');
        discountLine.classList.add('hidden');
    }
}

// Add real-time price calculation
const priceInput = document.getElementById('ticketPrice');
const quantityInput = document.getElementById('quantity');
const promoInput = document.getElementById('promoCode');

function updatePreview() {
    const price = parseFloat(priceInput.value) || 0;
    const qty = parseInt(quantityInput.value) || 0;
    const promo = promoInput.value.trim();
    
    if (price > 0 && qty > 0) {
        const tempTicket = new EventTicket('Preview', price, qty, promo);
        const total = tempTicket.calculateBill();
        const discount = tempTicket.calculateDiscount();
        const final = tempTicket.getFinalAmount();
        
        // Update button text with preview
        const submitBtn = document.querySelector('.btn-primary');
        if (discount > 0) {
            submitBtn.textContent = `Book Tickets - Rs. ${final.toFixed(2)} (${discount.toFixed(2)} saved!)`;
        } else {
            submitBtn.textContent = `Book Tickets - Rs. ${final.toFixed(2)}`;
        }
    } else {
        document.querySelector('.btn-primary').textContent = 'Calculate & Book Tickets';
    }
}

// Add event listeners for real-time updates
priceInput.addEventListener('input', updatePreview);
quantityInput.addEventListener('input', updatePreview);
promoInput.addEventListener('input', updatePreview);

// Add form validation styling
const requiredFields = document.querySelectorAll('input[required], select[required]');
requiredFields.forEach(field => {
    field.addEventListener('blur', function() {
        if (this.value.trim() === '') {
            this.style.borderColor = '#dc3545';
        } else {
            this.style.borderColor = '#28a745';
        }
    });
    
    field.addEventListener('input', function() {
        if (this.value.trim() !== '') {
            this.style.borderColor = '#28a745';
        }
    });
    
    field.addEventListener('change', function() {
        if (this.value.trim() !== '') {
            this.style.borderColor = '#28a745';
        }
    });
});

// Add promo code validation
promoInput.addEventListener('input', function() {
    const value = this.value.trim().toUpperCase();
    const small = this.nextElementSibling;
    
    if (value === 'EVENT10') {
        this.style.borderColor = '#28a745';
        this.style.backgroundColor = '#d4edda';
        small.textContent = '✅ Valid promo code! 10% discount applied';
        small.style.color = '#155724';
    } else if (value === '') {
        this.style.borderColor = '#e1e5e9';
        this.style.backgroundColor = 'white';
        small.textContent = 'Use "EVENT10" for 10% discount';
        small.style.color = '#666';
    } else {
        this.style.borderColor = '#ffc107';
        this.style.backgroundColor = '#fff3cd';
        small.textContent = '⚠️ Invalid promo code - no discount applied';
        small.style.color = '#856404';
    }
});