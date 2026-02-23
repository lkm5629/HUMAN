console.log('Hello js')

    let btn1 = document.querySelector('#btn1')
    console.log(1, btn1)

    //바디 태그 스크립트에서 불러오는 방법3(가장 많이 쓰임)
    window.addEventListener('load',init)

    function init(){
        let btn1 = document.querySelector('#btn1')
        console.log(2, btn1)

        const game = document.querySelector('#game')
        game.style.left = '10px'
        game.style.top = '300px'
        bind()
    }
    function btn3click(){
        const console = document.querySelector('#log')
        console.innerHTML += '<br>버튼3 클릭'
    }

    //바디 태그 스크립트에서 불러오는 방법2
    //onload="javascript:init();" 바디 태그에서 불러오는 방법
    //이건 스크립트 태그에서 불러오는 방법
    // window.onload = init;

    function bind(){
        const log = document.querySelector('#log')

        //버튼1
        const btn1 = document.querySelector('#btn1')
        btn1.onclick = function(){
            log.innerHTML += '<br>버튼1 클릭'
        }
        //onclick은 변수라서 하나의 값만 저장 됨
        btn1.onclick = function(){
            log.innerHTML += '<br>버튼1 click'
        }

        //버튼2
        const btn2 = document.querySelector('#btn2')
        //addeventListener, 동일한 이벤트에 여러 함수를 추가 가능
        btn2.addEventListener('click',function(){
          log.innerHTML += '<br>버튼2 click'  
        })
        btn2.addEventListener('click',function(){
          log.innerHTML += '<br>버튼2 click'  
        })

        //로그인 버튼을 눌렀을때
        //아이디와 비밀번호가
        //비어있지 않다면 
        //아이디, 비밀번호 출력
        //하나라도 비어 있다면 아이디는 필수
        //비밀번호 또한 필수

    // 로그인 버튼 가져오기
    let loginBtn = document.querySelector('#login')
    // 버튼 클릭
    loginBtn.addEventListener('click', function(){
    // 아이디, 비밀번호 입력값 가져오기
    let id = document.querySelector('#id')
    let pw = document.querySelector('#pw')
    // 조건1. 아이디와 비밀번호가 둘 다 비어있지 않을 때
    //trim() 적어주면 스페이스바도 감지됨 -> 아이디 또는 비밀번호 입력하라고 함
    if(id.value.trim() != '' && pw.value.trim() != ''){
        console.log(id.value)
        console.log(pw.value)
        //document.querySelector('#id')속의.value는 id임 두번 쓰면 안됨
        log.innerHTML += id.value+','+pw.value
        
    } //조건2. 아이디 또는 비밀번호가 비어있을 때 처리
    else if(id.value.trim() == '' || pw.value.trim() == '') {    
        log.innerHTML += '아이디 또는 비밀번호를 입력해주세요.'
    }

    })

    //글자를 계속 누르고 있으면 뜨는 것
    const id = document.querySelector('#id')
    document.querySelector('#id')
    .addEventListener('keydown', function(){
        log.innerHTML += '<br>keydown 발생'
    })
    document.querySelector('#id')
    .addEventListener('keyup', function(event){
        log.innerHTML += '<br>keyup 발생'
        console.log(event)
        console.log(event.key)
        console.log(event.keyCode)
        
        //엔터를 누르면 엔터 빵!!이란 글자 출력
        if(event.keyCode  == 13){
            console.log('엔터 빵!!')

            document.querySelector('#pw').focus()
        }
    })
    document.querySelector('#pw')
    .addEventListener('keyup', function(event){
        if(event.keyCode = 13){
            document.querySelector('#login').click()
        }
    })
    
    const btn4 = document.querySelector('#btn4')
    btn4.addEventListener('click',btn4click)

    //이벤트 제거
    btn4.removeEventListener('click',btn4click)

    document.querySelector('body').addEventListener('keydown',function(event){
        console.log('body event.keyCode: ',event.keyCode)

        const game = document.querySelector('#game')
        console.log('game.style.left: ',game.style.left)
        if(event.keyCode == 39){//오른쪽
            // game.style.left = '10px'
            game.style.left = (parseInt(game.style.left) + 10) + 'px'
            console.log(1,'game.style.left: ',game.style.left)
        }else if(event.keyCode == 37){//왼쪽
            console.log('game.style.left: ',game.style.left)
            game.style.left = (parseInt(game.style.left) - 10) + 'px'
        }
        else if(event.keyCode == 38){//위쪽
            console.log('game.style.left: ',game.style.top)
            game.style.top = (parseInt(game.style.top) - 10) + 'px'
        }

    })
    document.querySelector('#top').addEventListener('click',function(event){
        console.log(document.documentElement.scrollTop)
    })
    document.querySelector('#top').addEventListener('click',function(event){
        console.log(document.documentElement.scrollTop)
        // document.documentElement.scrollTop = 0
        window.scroll({
            top: 0,
            behavior: 'smooth'
        })

        //계산결과가 실시간으로 빠르게 반영 안됨
        // let top = document.documentElement.scrollTop
        // while(top > 0){
        //     document.documentElement.scrollTop -= 10
        //     top = document.documentElement.scrollTop

        // }
        //시간에 따라서 setTimeout 대량으로 만들어서
        //부드럽게 보이길 예상하는 코드
        // for(let i = document.documentElement.scrollTop; i>=0; i -= 10){
        //     let delay = 2000 - i
        //     setTimeout(function(){
        //         document.documentElement.scrollTop = i
        //     },delay)
        // }
    })
    //스크롤의 위치를 알고 싶을 때 사용 함
    window.addEventListener('scroll', function(){
        console.log(this.window.scrollY)
    })
        
    }

    function btn4click(){
            const log = document.querySelector('#log')
            log.innerHTML += '<br>버튼4 클릭'
        }
    

   
        
