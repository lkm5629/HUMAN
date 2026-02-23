window.addEventListener('load', function () {
    const log = document.querySelector('#log')
    window.addEventListener('resize', function () {
        const w = window.innerWidth;
        const h = window.innerHeight;

        log.innerHTML = `<br>너비:${w}, 높이:${h}` + log.innerHTML;
    })
    const id = this.document.querySelector('#id')
    id.addEventListener('focus', function () {
        id.style.backgroundColor = 'yellow'
    })
    id.addEventListener('blur', function () {
        id.style.dackgroundColor = ''
    })
    id.addEventListener('input', function () {

        const r = parseInt(Math.random() * 256)
        const g = parseInt(Math.random() * 256)
        const b = parseInt(Math.random() * 256)
        const a = Math.random()

        id.style.backgroundColor = `rgba(${r},${g},${b},${a})`
    })
    const from = this.document.querySelector('#from')
    const site = this.document.querySelector('#site')
    site.addEventListener('change', function () {
        console.log(site.value)
        // const from = document.querySelector('#from')

        if (site.value == 2) {
            //구글
            from.setAttribute('action', 'https://www.google.com/search')
        } else if (site.value == 1) {
            //네이버
            from.setAttribute('action', "https://search.naver.com/search.naver")

        }
    })
    from.addEventListener('submit', function (event) {
        //html 태그의 고유(기본) 기능을 막아줌
        //여기서는 submit의 기능을 막음
        event.preventDefault()

        //검색어가 두글자 이하면
        if (id.value.length <= 2) {
            alert('검색어는 두글자 이상입니다')
        } else {
            from.submit()
        }

    })
    this.addEventListener('copy', function (event) {
        event.preventDefault()
        this.alert('복사금지')
    })
    this.addEventListener('selectstart', function (event) {
        event.preventDefault()
    })

    this.document.querySelector('#parent')
        .addEventListener('click', function (event) {
            console.log('부모 클릭')

            //이벤트가 실제 이벤트가 발생한 Dom
            console.log('event.target: ', event.target)
            //이벤트가 적용되어 있는 Dom
            console.log('event.currentTarget: ', event.currentTarget)
            //자바스크립트에서는 this도 변수 취급 함
            console.log(this)
            //this === window가 화살표 함수로 쓰여졌을 땐 먹히지 않음;
            console.log('this == window 같음? ', this === event.currentTarget)
        })
    //자식을 클릭하면 부모 안에 자식이 있기 때문에 부모가 먼저 클릭
    //이후 자식 클릭 출력 됨
    this.document.querySelector('#child1')
        .addEventListener('click', function (event) {
            //나만 출력되도록!(단, 부모에 true가 있으면 안 먹힘)
            //전파 방지(부모로 전달되는 이벤트 방지)
            // event.stopPropagation()
            console.log('자식1 클릭')
        })
    //테이블 태그에 클릭 이벤트 주기
    //클릭 된 dom 출력
    //dom.classList.contain('chk')로 
    //checkbox 일 경우만 value 출력
    // this.document.querySelector('#board')
    //     .addEventListener('click', function (evt) {
    //         console.log(evt.target)//여기까지 하면 evt.target 가 돔이 된 것임

    //         if (evt.target.classList.contains('chk')) {
    //             console.log(evt.target.value)//evt.target의 value
    //         }
    //         //5. 제목을 클릭 했을 때만 내용이 나오도록
    //         if (evt.target.classList.contains('title')) {
    //             const text = evt.target.innerText
    //             console.log(text)
    //         }

    //     })
    //테이블에 위임하지 않고
    //tr에 위임하도록

    //배열이라 변수 안에 넣어줘야 함
    const trs = document.querySelectorAll('#board tr')

    for (let i = 0; i < trs.length; i++) {
        trs[i].addEventListener('click', function (evt) {

            //7. 무조건 제목의 내용이 출력되도록
            //this = evt.currentTarget 대체 가능
            console.log(evt.currentTarget.querySelector('.title')
                .textContent)
            //8. 체크 박스 클릭시 제목이 나오지 않게 출력

            //체크 박스가 아닐 때는
            //제목이 출력하면 원하는 결과가 나옴
            // if (!(evt.target.classList.contains('chk'))) {//체크 박스 클릭시
            //     console.log(evt.currentTarget.querySelector('.title')
            //         .textContent)
            // }

        })
        trs[i].querySelector('input.chk')
            .addEventListener('click', function (event) {
                event.stopPropagation()

                //부모로 이동
                console.log('this.parentNode', this.parentNode)
                console.log('this.parentNode', this.parentNode.parentNode)

                //9. 체크박스 클릭시 그 줄의 제목 출력

                //this.parentNode.parentNode 부모의 부모에서(dom 역할)
                //찾는다 .querySelector('.title')을
                //.textContent (내용)
                //this.parentNode.parentNode.querySelector('.title') 여기까지 dom
                console.log(this.parentNode.parentNode
                    .querySelector('.title').textContent)
            })
    }



})
// console.log('밖에서 this', this)
// console.log('밖에서 window', this === window)

