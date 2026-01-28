document.addEventListener("DOMContentLoaded", function() {
    const form = document.getElementById("coordinateForm");

    form.addEventListener("submit", function(event) {
        event.preventDefault();

        const xInput = document.getElementById('xInput').value;
        const yInput = document.querySelector('input[name="y"]:checked');
        const rValue = document.getElementById('rValue').value;

        if (!isValidX(xInput)) {
            displayError("Координата X должна быть числом в диапазоне от -3 до 3.");
            return;
        }

        if (!yInput) {
            displayError("Пожалуйста, выберите значение для координаты Y.");
            return;
        }

        if (!rValue) {
            displayError("Пожалуйста, выберите значение для параметра R.");
            return;
        }

        const x = parseFloat(xInput);
        const y = parseFloat(yInput.value);
        const r = parseFloat(rValue);

        clearError();

        const url = `http://localhost:8080/fcgi-bin/web_lab1.jar?x=${x}&y=${y}&r=${r}`;
        fetch(url, {
            method: 'GET'
        })
            .then(response => response.json())
            .then(result => {
                console.log('Ответ от сервера:', result);
                displayResponse(result);
                addResultToTable(x, y, r, result.hit);
                resetForm();
            })
            .catch(error => {
                console.error('Ошибка:', error);
            });
    });

    function isValidX(value) {
        const num = parseFloat(value);
        return !isNaN(num) && num >= -3 && num <= 3;
    }

    function addResultToTable(x, y, rValue, result) {
        const resultTableBody = document.querySelector('#resultTable tbody');
        const row = document.createElement('tr');

        row.innerHTML = `
            <td>${x}</td>
            <td>${y}</td>
            <td>${rValue}</td>
            <td>${result}</td>
        `;

        resultTableBody.appendChild(row);
    }

    function resetForm() {
        document.getElementById('xInput').value = '';

        const yRadios = document.querySelectorAll('input[name="y"]');
        yRadios.forEach(radio => {
            radio.checked = false;
        });

        document.getElementById('rValue').value = '';

        const rButtons = document.querySelectorAll('.rButton');
        rButtons.forEach(button => {
            button.classList.remove('selected');
        });
        document.getElementById('selectedR').innerText = `Параметр R:`;
    }

    document.querySelectorAll('.rButton').forEach(button => {
        button.addEventListener('click', function() {
            document.querySelectorAll('.rButton').forEach(btn => {
                btn.classList.remove('selected');
            });
            this.classList.add('selected');
        });
    });

    window.selectR = function(value) {
        document.getElementById('rValue').value = value;
        document.getElementById('selectedR').innerText = `Параметр R: ${value}`;
    };

    function displayError(message) {
        const errorMessageDiv = document.getElementById('error-message');
        errorMessageDiv.innerText = message;
    }

    function clearError() {
        const errorMessageDiv = document.getElementById('error-message');
        errorMessageDiv.innerText = '';
    }
    function displayResponse(result) {
        const responseText = document.getElementById('responseText');
        responseText.innerText = `${JSON.stringify(result.hit)}`;
    }
});
