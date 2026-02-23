window.addEventListener('load', function () {
    bind()
})

function bind() {
    const btn1 = document.querySelector('#btn1')
    btn1.addEventListener('click', function () {
        //객체 생성
        const xhr = new XMLHttpRequest();

        //보낼 준비
        //방식 method, 주소
        xhr.open('get', 'https://jsonplaceholder.typicode.com/users')

        //보내기
        xhr.send()

        //언제 올지 모르므로 갔다 오는 이벤트 함수인 onload 사용 해줌
        xhr.onload = function () {
            console.log('다녀왔습니다.')
            //상자를 열어보면 보냈던 값이 들어 있음(콘솔에서 확인 가능)
            console.log(xhr.responseText)

            //두번째 사람의 이름 출력
            //parse: json 문법의 문자열을 json 객체로 만들어줌
            //xresponseTexthr. = xhr안의 글자(responseText)
            let j = JSON.parse(xhr.responseText)//에러 안 남

            //문자열 ->JSON 객체를 출력 함(객체로 바꾼 것)
            console.log(j)
            //xresponseTexthr안의 파일에서 뽑을 것을 추출해옴
            console.log(j[1].name)
            //세번째 사람의 lat 출력
            console.log(j[2].address.geo.lat)


        }
    })
    const btn2 = document.querySelector('#btn2')
    btn2.addEventListener('click', function () {
        //객체 생성
        const xhr1 = new XMLHttpRequest();

        //보낼 준비
        //방식 method, 주소
        xhr1.open('get', '17_json.html')
        //보내기
        xhr1.send()
        xhr1.onload = function () {
            //상자를 열어보면 보냈던 값이 들어 있음(콘솔에서 확인 가능)
            console.log(xhr1.responseText)
        }
    })
    const btn3 = document.querySelector('#btn3')
    btn3.addEventListener('click', function () {
        //객체 생성
        const xhr1 = new XMLHttpRequest();

        //보낼 준비
        //방식 method, 주소

        //일반 인증키 변수에 담아줌(너무 길어서)
        const key = '3cd0b9053595abc0b6f45457922321d7896e34a48ed04b5e2cb774b4b39277b3'
        let url = 'http://apis.data.go.kr/1360000/VilageFcstInfoService_2.0/getUltraSrtFcst'
        url += '?serviceKey=' + key
        url += '&numOfRows=1000'
        url += '&dataType=JSON'
        url += '&base_date=20260212'
        url += '&base_time=1300'
        url += '&nx=63'
        url += '&ny=110'

        xhr1.open('get', url)
        //보내기
        xhr1.send()

        xhr1.onload = function () {
            //상자를 열어보면 보냈던 값이 들어 있음(콘솔에서 확인 가능)
            //JSON으로 변환
            let w = JSON.parse(xhr1.responseText)
            console.log(w)
            //첫번째 자료의 카테고리와, fcstValue 출력
            console.log(w.response.body.items.item[0])
            console.log(w.response.body.items.item[0].category)
            console.log(w.response.body.items.item[0].fcstValue)

            //또 다른 방법

            // json.TH1 = {}
            // json['RN1'] = {}
            // json['REH'] = {}


            let json = {}
            let ww = w.response.body.items.item

            //T1H, RN1,REH 모두 출력
            //i는 인덱스가 아닌 값임
            for (let i of ww) {
                //i의 카테고리가 T1H, RN1,REH 인 것
                if (i.category == 'T1H' || i.category == 'RN1'
                    || i.category == 'REH') {
                    console.log(i)

                    //3. 2번 내용을 html 테이블로 출력
                    //햅틱: 편한 코드 생성
                    document.querySelector('#temp').innerHTML += `
                        <tr>
                            <td>${i.fcstTime}</td>
                            <td>${i.fcstValue}</td>
                        </tr>
                    `
                    // //조건이 undifinded면 배열 만들기
                    // if (json[i.fcstTime]) {
                    //     i.fcstTime = {}
                    // }
                    // json[i.fcstTime][i.category] = i
                }
            }

        }
    })

    const btn4 = document.querySelector('#btn4')
    btn4.addEventListener('click', function () {
        //객체 생성
        const xhr = new XMLHttpRequest();

        //보낼 준비
        //방식 method, 주소
        xhr.open('get', 'https://jsonplaceholder.typicode.com/users')

        //보내기
        xhr.send()

        //언제 올지 모르므로 갔다 오는 이벤트 함수인 onload 사용 해줌
        xhr.onload = function () {
            //상자를 열어보면 보냈던 값이 들어 있음(콘솔에서 확인 가능)
            console.log(xhr.responseText)

            //두번째 사람의 이름 출력
            //parse: json 문법의 문자열을 json 객체로 만들어줌
            //xresponseTexthr. = xhr안의 글자(responseText)
            let j = JSON.parse(xhr.responseText)//에러 안 남

            //문자열 ->JSON 객체를 출력 함(객체로 바꾼 것)
            console.log(j)
        }
        const url = 'https://jsonplaceholder.typicode.com/users'
        const option = {
            method: 'get'
        }
        // 1. 서버에 데이터 요청 (주소, 옵션)
        fetch(url, option)
            // 2. 응답 보따리에서 데이터 알맹이(JSON)만 추출
            .then(function (response) {
                return response.json()
            })
            // 3. 추출된 데이터를 실제 사용 (출력 등)
            .then(function (json) {
                console.log(json)
            })
            // 4. 에러 발생 시 처리
            .catch(function (error) {
                console.error(error)
            })
    })

    const btn5 = document.querySelector('#btn5')
    btn5.addEventListener('click', function () {
        // 1. 객체 생성 및 요청 준비
        const xhr = new XMLHttpRequest()
        xhr.open('get', 'https://jsonplaceholder.typicode.com/users')

        // 2. 서버로 요청 발송
        xhr.send()

        // 3. 통신 상태가 변할 때마다 실행 (0~4 단계)
        xhr.onreadystatechange = function () {
            // 현재 통신 단계 출력 (4가 완료 단계)
            console.log(xhr.readyState)
            if (whr.readyState == 4) {
                if (xhr.readyState == 4) {
                    console.loggfds('다녀왔어')
                }
            }
        }
    })
    const btn6 = document.querySelector('#btn6')
    btn6.addEventListener('click', function () {
        // 1. 객체 생성 및 요청 준비
        const xhr = new XMLHttpRequest()
        xhr.open('get', 'https://jsonplaceholder.typicode.com/users')

        // 2. 서버로 요청 발송
        xhr.send()
        $.ajax({
            url:'https://jsonplaceholder.typicode.com/users',
            type: 'get', //method,
            success: function(data){
                console.log('성공')
                //자동으로 json으로 바뀌어 옴
                console.log(data)
            },
            error: function(error){
                console.log('실패')
                console.log(error)
            },
            complet: function(){
                console.log('무조건 실행')
            }

        })
        

    })
    const btn7 = document.querySelector('#btn7')
    btn7.addEventListener('click', function () {
        // 1. 객체 생성 및 요청 준비
        const xhr = new XMLHttpRequest()
        xhr.open('get', 'https://jsonplaceholder.typicode.com/users')
        // 2. 서버로 요청 발송
        xhr.send()
        $.ajax({
            url:'https://jsonplaceholder.typicode.com/users',
            type: 'get'
            }).done(function(data){
                console.log('성공')
                console.log(data)
            }).fail(function(error){
                console.log('실패')
                console.log(error)
            }).always(function(){
                console.log('무조건 실행')
            })
        })

        //예전 방식
        //fetch(url, option)
        // .then(function (response) {
        //     return response.json()
        // })
        // .then(function (json) {
        //     console.log(json)
        // })
        // .catch(function (error) {
        //     console.log(error)
        // })


        //같은 코드이지만 가독성이 좋은 요즘 방식의 코드
        //let response = await fetch(url, option)
        //let json = await response.json
        //consle.log(json)
    
    
}