class DynamicArray {
    /**
     * @constructor
     * @param {number} capacity
     */
    constructor(capacity) {
        this.capacity = capacity;
        this.arr = new Array(capacity);
        this.size = 0;
    }

    /**
     * @param {number} i
     * @returns {number}
     */
    get(i) {
        return this.arr[i];
    }

    /**
     * @param {number} i
     * @param {number} n
     * @returns {void}
     */
    set(i, n) {
        this.arr[i] = n;
    }

    /**
     * @param {number} n
     * @returns {void}
     */
    pushback(n) {
        if (this.size === this.capacity)
        {
            this.resize();
        }
        this.arr[this.size] = n;
        this.size++;
    }

    /**
     * @returns {number}
     */
    popback() {
        this.size--;
        let removed = this.arr[this.size];
        let newArr = new Array(this.capacity);

        for (let i = 0; i < this.size; i++)
        {
            newArr[i] = this.arr[i];
        }
        this.arr = newArr;
        return removed;
    }

    /**
     * @returns {void}
     */
    resize() {
        this.capacity *= 2;
        let newArr = new Array(this.capacity);

        for (let i = 0; i < this.size; i++)
        {
            newArr[i] = this.arr[i];
        }
        this.arr = newArr;

    }

    /**
     * @returns {number}
     */
    getSize() {
        return this.size;
    }

    /**
     * @returns {number}
     */
    getCapacity() {
        return this.capacity;
    }
}
