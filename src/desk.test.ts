import {expect,it} from 'vitest'
import {fresh,select,toDraft,evidenceCsv,categories,stages} from './desk'
const sample=(id:string,title:string,category:string,due:string,amount=0)=>({...fresh(),id,title,category,due,owner:'Review lead',amount,target:10})
it('filters title, coordinator and category, then sorts by date or value',()=>{
 const rows=[sample('1','Late',categories[0],'2027-02-20',2),sample('2','Early',categories[0],'2027-02-01',1),sample('3','Other',categories[1],'2027-01-01')]
 expect(select(rows,' review lead ',categories[0],'due').map(r=>r.id)).toEqual(['2','1'])
 expect(select(rows,'',''+categories[0],'amount').map(r=>r.id)).toEqual(['1','2'])
 expect(select(rows,'missing','','title')).toEqual([])
})
it('checks the reference, integer counts and completion gate before sending a write',()=>{
 const input={...fresh(),title:'  Test run ',owner:'Example team',context:'SHIFT-27',due:'2027-02-10',notes:'The reviewer compared matching sample periods and observed 11 kW against the 10 kW target.',amount:7,target:10}
 expect(()=>toDraft(fresh())).toThrow('Complete every field')
 expect(toDraft(input).title).toBe('Test run')
 expect(()=>toDraft({...input,context:'WRONG'})).toThrow('Enter a reference')
 expect(()=>toDraft({...input,target:0})).toThrow('whole number')
 expect(()=>toDraft({...input,stage:stages[2]})).toThrow('Observed reduction must reach the trial target before marking it met.')
 expect(()=>toDraft({...input,stage:stages[2],amount:11,notes:'No'})).toThrow('Describe the observation and result before completing this record.')
 expect(toDraft({...input,stage:stages[2],amount:11}).stage).toBe(stages[2])
})
it('exports only completed evidence with both quantities and protects spreadsheet cells',()=>{
 const row={...sample('7','+review',categories[0],'2027-02-01',11),stage:stages[2],notes:'Follow up, then say "done".'}
 const csv=evidenceCsv([row,sample('8','Unfinished',categories[1],'2027-02-02')])
 expect(csv).toContain('"Observed reduction (kW)","Trial target (kW)"')
 expect(csv).toContain('"11","10"')
 expect(csv).toContain('"\'+review"')
 expect(csv).not.toContain('Unfinished')
})
